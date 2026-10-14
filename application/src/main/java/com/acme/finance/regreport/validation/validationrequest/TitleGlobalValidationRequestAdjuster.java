package com.acme.finance.regreport.validation.validationrequest;

import java.util.Map;

public record TitleGlobalValidationRequestAdjuster(Map<String, Double> factors) implements GlobalValidationRequestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalValidationRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
