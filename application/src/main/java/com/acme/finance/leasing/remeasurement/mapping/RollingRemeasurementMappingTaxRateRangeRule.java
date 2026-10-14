package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementMappingTaxRateRangeRule(
        double min,
        double max) implements RollingRemeasurementMappingRule {
    @Override
    public List<String> check(RollingRemeasurementMapping item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
