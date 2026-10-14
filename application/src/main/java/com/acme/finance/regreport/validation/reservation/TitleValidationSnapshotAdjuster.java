package com.acme.finance.regreport.validation.reservation;

import java.util.Map;

public record TitleValidationSnapshotAdjuster(Map<String, Double> factors) implements ValidationSnapshotStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ValidationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
