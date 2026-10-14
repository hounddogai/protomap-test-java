package com.acme.finance.regreport.validation.validationrequest;

import java.util.Map;

public record LocaleValidationAllocationAdjuster(Map<String, Double> factors) implements ValidationAllocationFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ValidationAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
