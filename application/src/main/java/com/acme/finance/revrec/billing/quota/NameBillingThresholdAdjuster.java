package com.acme.finance.revrec.billing.quota;

import java.util.Map;

public record NameBillingThresholdAdjuster(Map<String, Double> factors) implements BillingThresholdAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BillingThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
