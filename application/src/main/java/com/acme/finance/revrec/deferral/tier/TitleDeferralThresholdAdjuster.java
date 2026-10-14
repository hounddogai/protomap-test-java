package com.acme.finance.revrec.deferral.tier;

import java.util.Map;

public record TitleDeferralThresholdAdjuster(Map<String, Double> factors) implements DeferralThresholdStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DeferralThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
