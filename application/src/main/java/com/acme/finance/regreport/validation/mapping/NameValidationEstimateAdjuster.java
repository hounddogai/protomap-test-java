package com.acme.finance.regreport.validation.mapping;

import java.util.Map;

public record NameValidationEstimateAdjuster(Map<String, Double> factors) implements ValidationEstimateAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ValidationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
