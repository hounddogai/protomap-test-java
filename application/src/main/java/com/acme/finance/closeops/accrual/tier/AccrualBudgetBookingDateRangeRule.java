package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public record AccrualBudgetBookingDateRangeRule(int min, int max) implements AccrualBudgetRule {
    @Override
    public List<String> check(AccrualBudget item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
