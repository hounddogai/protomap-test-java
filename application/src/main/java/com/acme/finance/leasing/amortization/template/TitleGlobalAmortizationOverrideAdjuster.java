package com.acme.finance.leasing.amortization.template;

import java.util.Map;

public record TitleGlobalAmortizationOverrideAdjuster(
        Map<String, Double> factors) implements GlobalAmortizationOverrideAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalAmortizationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
