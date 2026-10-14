package com.acme.finance.revrec.billing.metric;

public record MinimumRegionalBillingSegmentAdjuster(double minimum) implements RegionalBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalBillingSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
