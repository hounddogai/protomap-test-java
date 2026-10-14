package com.acme.finance.taxops.nexus.target;

public record CapNexusTargetAdjuster(double cap) implements NexusTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusTarget item, double value) {
        return Math.min(value, cap);
    }
}
