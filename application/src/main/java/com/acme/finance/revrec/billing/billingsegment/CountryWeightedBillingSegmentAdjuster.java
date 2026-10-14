package com.acme.finance.revrec.billing.billingsegment;

import java.util.Map;

public record CountryWeightedBillingSegmentAdjuster(Map<String, Double> factors) implements WeightedBillingSegmentStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedBillingSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
