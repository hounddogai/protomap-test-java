package com.acme.finance.revrec.deferral.adjustment;

public record PercentDefaultDeferralSegmentAdjuster(double percent) implements DefaultDeferralSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultDeferralSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
