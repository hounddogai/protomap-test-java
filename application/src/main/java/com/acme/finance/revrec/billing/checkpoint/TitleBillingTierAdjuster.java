package com.acme.finance.revrec.billing.checkpoint;

import java.util.Map;

public record TitleBillingTierAdjuster(Map<String, Double> factors) implements BillingTierModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BillingTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
