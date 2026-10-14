package com.acme.finance.regreport.validation.validationtemplate;

import java.util.Map;

public record LabelWeightedValidationPlanAdjuster(Map<String, Double> factors) implements WeightedValidationPlanFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedValidationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
