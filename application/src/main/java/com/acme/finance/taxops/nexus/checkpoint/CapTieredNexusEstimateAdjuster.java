package com.acme.finance.taxops.nexus.checkpoint;

public record CapTieredNexusEstimateAdjuster(double cap) implements TieredNexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredNexusEstimate item, double value) {
        return Math.min(value, cap);
    }
}
