package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;

public record TieredWeightedBillingSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedBillingSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
