package com.acme.finance.revrec.billing.metric;

public record PercentRegionalBillingSegmentAdjuster(double percent) implements RegionalBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalBillingSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
