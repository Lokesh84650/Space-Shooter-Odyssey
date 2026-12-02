package com.spaceshooterodyssey.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.spaceshooterodyssey.entity.Player;
import com.spaceshooterodyssey.repository.PlayerRepository;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public Player registerPlayer(Player player) {
    if (playerRepository.existsByEmail(player.getEmail())) {
        throw new RuntimeException("Email already registered!");
    }

    String rawPassword = player.getPassword();
    String encodedPassword = passwordEncoder.encode(rawPassword);

    System.out.println("REGISTER CHECK - Password received: " + (rawPassword != null));
    System.out.println("REGISTER CHECK - Hash length: " + encodedPassword.length());
    System.out.println("REGISTER CHECK - Password matches generated hash: " +
            passwordEncoder.matches(rawPassword, encodedPassword));

    player.setPassword(encodedPassword);
    return playerRepository.save(player);
}
    
public Player loginPlayer(String email, String password) {

    Player player = playerRepository.findByEmail(email);

    System.out.println("LOGIN CHECK - Player found: " + (player != null));

    if (player == null) {
        throw new RuntimeException("Invalid email or password!");
    }

    boolean passwordMatches = passwordEncoder.matches(
            password,
            player.getPassword()
    );

    System.out.println("LOGIN CHECK - Password matches: " + passwordMatches);

    if (!passwordMatches) {
        throw new RuntimeException("Invalid email or password!");
    }

    return player;
}
}
