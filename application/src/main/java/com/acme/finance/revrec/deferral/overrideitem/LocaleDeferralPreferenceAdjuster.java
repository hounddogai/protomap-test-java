package com.acme.finance.revrec.deferral.overrideitem;

import java.util.Map;

public record LocaleDeferralPreferenceAdjuster(Map<String, Double> factors) implements DeferralPreferenceStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(DeferralPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
