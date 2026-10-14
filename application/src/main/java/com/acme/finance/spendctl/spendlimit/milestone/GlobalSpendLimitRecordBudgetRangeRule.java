package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitRecordBudgetRangeRule(double min, double max) implements GlobalSpendLimitRecordRule {
    @Override
    public List<String> check(GlobalSpendLimitRecord item) {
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
