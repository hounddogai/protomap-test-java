package com.acme.finance.taxops.nexus.target;

public record PercentNexusRollupAdjuster(double percent) implements NexusRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
