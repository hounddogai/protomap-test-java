package com.acme.finance.revrec.deferral.adjustment;

public record CapDefaultDeferralSegmentAdjuster(double cap) implements DefaultDeferralSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultDeferralSegment item, double value) {
        return Math.min(value, cap);
    }
}
