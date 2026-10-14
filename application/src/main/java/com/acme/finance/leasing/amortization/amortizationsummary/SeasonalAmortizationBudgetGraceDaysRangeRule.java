package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAmortizationBudgetGraceDaysRangeRule(int min, int max) implements SeasonalAmortizationBudgetRule {
    @Override
    public List<String> check(SeasonalAmortizationBudget item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
