package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMetricMaximumRangeRule(double min, double max) implements TaxReturnMetricRule {
    @Override
    public List<String> check(TaxReturnMetric item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
