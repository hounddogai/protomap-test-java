package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationBudgetRatioRangeRule(double min, double max) implements LegacyAmortizationBudgetRule {
    @Override
    public List<String> check(LegacyAmortizationBudget item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
