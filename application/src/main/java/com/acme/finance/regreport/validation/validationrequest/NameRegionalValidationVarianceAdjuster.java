package com.acme.finance.regreport.validation.validationrequest;

import java.util.Map;

public record NameRegionalValidationVarianceAdjuster(
        Map<String, Double> factors) implements RegionalValidationVarianceAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RegionalValidationVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
