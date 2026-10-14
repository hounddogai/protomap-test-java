package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public record AccrualMetricInterestRateRangeRule(double min, double max) implements AccrualMetricRule {
    @Override
    public List<String> check(AccrualMetric item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
