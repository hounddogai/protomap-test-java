package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseBudgetWindowDaysRangeRule(int min, int max) implements PrimaryLeaseBudgetRule {
    @Override
    public List<String> check(PrimaryLeaseBudget item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
