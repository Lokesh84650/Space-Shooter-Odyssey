
import React, { useEffect, useRef } from "react";
import Phaser from "phaser";
import SpaceScene from "./SpaceScene";

function PhaserGame({
    selectedShip = "Interceptor",
    selectedMission = null,
    sessionId = null
}) {
    const gameRef = useRef(null);

    useEffect(() => {
        if (!sessionId || !gameRef.current) {
            return;
        }

        const config = {
            type: Phaser.AUTO,
            width: 900,
            height: 600,
            parent: gameRef.current,
            backgroundColor: "#08091F",

         scale: {
    mode: Phaser.Scale.RESIZE,
    autoCenter: Phaser.Scale.CENTER_BOTH,
    parent: gameRef.current,
    fullscreenTarget: gameRef.current
},
            scene: [SpaceScene]
        };

        const game = new Phaser.Game(config);

        game.events.once(Phaser.Core.Events.READY, () => {
            game.scene.start("SpaceScene", {
                selectedShip,
                selectedMission,
                sessionId
            });
        });

        return () => {
            game.destroy(true);
        };
    }, [selectedShip, selectedMission, sessionId]);

    return (
        <div className="phaser-game-container">
            <div ref={gameRef}></div>
        </div>
    );
}

export default PhaserGame;
