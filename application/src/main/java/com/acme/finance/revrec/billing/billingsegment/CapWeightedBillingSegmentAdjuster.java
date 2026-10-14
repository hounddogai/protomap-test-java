package com.acme.finance.revrec.billing.billingsegment;

public record CapWeightedBillingSegmentAdjuster(double cap) implements WeightedBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedBillingSegment item, double value) {
        return Math.min(value, cap);
    }
}
