package com.acme.finance.taxops.nexus.checkpoint;

public record TieredNexusEstimateAttemptsOffsetAdjuster(double weight) implements TieredNexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(TieredNexusEstimate item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
