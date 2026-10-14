package com.acme.finance.revrec.billing.billingsegment;

public record MinimumWeightedBillingSegmentAdjuster(double minimum) implements WeightedBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedBillingSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
