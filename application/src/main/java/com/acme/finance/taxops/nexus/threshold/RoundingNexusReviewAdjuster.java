package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusReviewAdjuster(double step) implements NexusReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
