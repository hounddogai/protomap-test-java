package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnAdjustmentExposureRangeRule(
        double min,
        double max) implements RegionalTaxReturnAdjustmentRule {
    @Override
    public List<String> check(RegionalTaxReturnAdjustment item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
