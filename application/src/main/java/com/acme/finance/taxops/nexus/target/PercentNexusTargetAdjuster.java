package com.acme.finance.taxops.nexus.target;

public record PercentNexusTargetAdjuster(double percent) implements NexusTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
