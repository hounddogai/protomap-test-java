package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusEstimateAdjuster(double step) implements NexusEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
