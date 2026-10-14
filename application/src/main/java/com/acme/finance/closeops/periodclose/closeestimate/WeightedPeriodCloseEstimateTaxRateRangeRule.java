package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseEstimateTaxRateRangeRule(
        double min,
        double max) implements WeightedPeriodCloseEstimateRule {
    @Override
    public List<String> check(WeightedPeriodCloseEstimate item) {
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
