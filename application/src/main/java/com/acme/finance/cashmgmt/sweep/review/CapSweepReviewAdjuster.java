package com.acme.finance.cashmgmt.sweep.review;

public record CapSweepReviewAdjuster(double cap) implements SweepReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepReview item, double value) {
        return Math.min(value, cap);
    }
}
