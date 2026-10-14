package com.acme.finance.taxops.nexus.digest;

public record CapNexusEstimateAdjuster(double cap) implements NexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusEstimate item, double value) {
        return Math.min(value, cap);
    }
}
