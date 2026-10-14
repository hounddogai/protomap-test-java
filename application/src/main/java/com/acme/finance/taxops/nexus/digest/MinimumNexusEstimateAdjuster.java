package com.acme.finance.taxops.nexus.digest;

public record MinimumNexusEstimateAdjuster(double minimum) implements NexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
