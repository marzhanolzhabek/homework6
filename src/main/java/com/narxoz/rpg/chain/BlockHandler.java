package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public class BlockHandler extends DefenseHandler {
    private final double blockPercent;

    public BlockHandler(double blockPercent) { this.blockPercent = blockPercent; }

    @Override
    public void handle(int incomingDamage, ArenaFighter target) {
        int blocked = (int)(incomingDamage * blockPercent);
        int remaining = incomingDamage - blocked;
        System.out.println("[Block] " + target.getName() + " blocks " + blocked + " damage.");
        passToNext(remaining, target);
    }
}