package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.Map;

public record RegionRenewalPreferenceAdjuster(Map<String, Double> factors) implements RenewalPreferenceModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RenewalPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
