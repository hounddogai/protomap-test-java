package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotMetricExposureRangeRule(double min, double max) implements BatchedTaxLotMetricRule {
    @Override
    public List<String> check(BatchedTaxLotMetric item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
