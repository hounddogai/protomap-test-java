package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalBillingSegmentAdjuster(double step) implements RegionalBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalBillingSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
