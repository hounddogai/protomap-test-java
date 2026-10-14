package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardBudgetWindowDaysRangeRule(int min, int max) implements PurchaseCardBudgetRule {
    @Override
    public List<String> check(PurchaseCardBudget item) {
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
