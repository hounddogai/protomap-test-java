package com.acme.finance.taxops.nexus.checkpoint;

public record PercentNexusVarianceAdjuster(double percent) implements NexusVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
