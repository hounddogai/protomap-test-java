package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record FilingQuotaBudgetRangeRule(double min, double max) implements FilingQuotaRule {
    @Override
    public List<String> check(FilingQuota item) {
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
