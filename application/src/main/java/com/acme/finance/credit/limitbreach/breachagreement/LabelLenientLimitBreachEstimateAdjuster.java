package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.Map;

public record LabelLenientLimitBreachEstimateAdjuster(
        Map<String, Double> factors) implements LenientLimitBreachEstimateStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientLimitBreachEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
