package com.acme.finance.revrec.billing.budget;

import java.util.Map;

public record RegionRegionalBillingEstimateAdjuster(
        Map<String, Double> factors) implements RegionalBillingEstimateFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RegionalBillingEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
