package com.acme.finance.taxops.nexus.target;

public record CapNexusRollupAdjuster(double cap) implements NexusRollupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusRollup item, double value) {
        return Math.min(value, cap);
    }
}
