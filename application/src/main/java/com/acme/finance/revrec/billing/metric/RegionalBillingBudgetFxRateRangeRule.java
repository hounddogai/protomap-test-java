package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingBudgetFxRateRangeRule(double min, double max) implements RegionalBillingBudgetRule {
    @Override
    public List<String> check(RegionalBillingBudget item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
