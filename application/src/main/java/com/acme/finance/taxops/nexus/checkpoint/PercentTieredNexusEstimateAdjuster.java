package com.acme.finance.taxops.nexus.checkpoint;

public record PercentTieredNexusEstimateAdjuster(double percent) implements TieredNexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredNexusEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
