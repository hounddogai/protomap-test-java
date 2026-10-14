package com.acme.finance.taxops.nexus.score;

public record CapNexusScoreAdjuster(double cap) implements NexusScoreFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusScore item, double value) {
        return Math.min(value, cap);
    }
}
