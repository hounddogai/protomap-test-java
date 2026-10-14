package com.acme.finance.revrec.deferral.slot;

public record MinimumDeferralSegmentAdjuster(double minimum) implements DeferralSegmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
