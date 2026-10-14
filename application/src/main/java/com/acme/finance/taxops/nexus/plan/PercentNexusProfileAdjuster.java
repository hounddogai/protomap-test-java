package com.acme.finance.taxops.nexus.plan;

public record PercentNexusProfileAdjuster(double percent) implements NexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
