package com.acme.finance.revrec.billing.metric;

import java.util.List;

public record TieredRegionalBillingSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalBillingSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
