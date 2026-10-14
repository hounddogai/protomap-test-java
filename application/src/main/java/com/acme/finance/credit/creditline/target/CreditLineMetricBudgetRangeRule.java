package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMetricBudgetRangeRule(double min, double max) implements CreditLineMetricRule {
    @Override
    public List<String> check(CreditLineMetric item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
