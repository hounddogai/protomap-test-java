package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingMetricBudgetRangeRule(double min, double max) implements ManualFilingMetricRule {
    @Override
    public List<String> check(ManualFilingMetric item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
