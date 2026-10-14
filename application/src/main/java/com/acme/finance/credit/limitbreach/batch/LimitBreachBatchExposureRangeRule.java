package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBatchExposureRangeRule(double min, double max) implements LimitBreachBatchRule {
    @Override
    public List<String> check(LimitBreachBatch item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
