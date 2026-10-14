package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record CapTieredSweepReviewAdjuster(double cap) implements TieredSweepReviewModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredSweepReview item, double value) {
        return Math.min(value, cap);
    }
}
