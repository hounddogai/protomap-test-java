package com.acme.finance.taxops.nexus.threshold;

public record CapNexusReviewAdjuster(double cap) implements NexusReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusReview item, double value) {
        return Math.min(value, cap);
    }
}
