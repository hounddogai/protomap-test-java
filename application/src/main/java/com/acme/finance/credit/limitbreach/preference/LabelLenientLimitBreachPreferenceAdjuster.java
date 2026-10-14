package com.acme.finance.credit.limitbreach.preference;

import java.util.Map;

public record LabelLenientLimitBreachPreferenceAdjuster(
        Map<String, Double> factors) implements LenientLimitBreachPreferenceAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientLimitBreachPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
