package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedWithholdingBundleExposureRangeRule(
        double min,
        double max) implements WeightedWithholdingBundleRule {
    @Override
    public List<String> check(WeightedWithholdingBundle item) {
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
