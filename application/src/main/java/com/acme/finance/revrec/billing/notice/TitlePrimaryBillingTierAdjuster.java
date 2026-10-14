package com.acme.finance.revrec.billing.notice;

import java.util.Map;

public record TitlePrimaryBillingTierAdjuster(Map<String, Double> factors) implements PrimaryBillingTierStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryBillingTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
