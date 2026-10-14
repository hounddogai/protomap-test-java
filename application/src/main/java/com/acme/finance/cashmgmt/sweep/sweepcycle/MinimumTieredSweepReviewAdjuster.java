package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record MinimumTieredSweepReviewAdjuster(double minimum) implements TieredSweepReviewModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredSweepReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
