package com.acme.finance.revrec.billing.cycle;

import java.util.Map;

public record TitleBillingEstimateAdjuster(Map<String, Double> factors) implements BillingEstimateFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BillingEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
