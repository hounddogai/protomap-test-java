package com.acme.finance.revrec.deferral.slot;

public record DeferralSegmentCeilingOffsetAdjuster(double weight) implements DeferralSegmentFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(DeferralSegment item, double value) {
        return value + item.getCeiling() * weight;
    }
}
