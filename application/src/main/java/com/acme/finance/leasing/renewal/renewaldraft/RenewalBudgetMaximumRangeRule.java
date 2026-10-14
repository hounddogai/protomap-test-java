package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record RenewalBudgetMaximumRangeRule(double min, double max) implements RenewalBudgetRule {
    @Override
    public List<String> check(RenewalBudget item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
