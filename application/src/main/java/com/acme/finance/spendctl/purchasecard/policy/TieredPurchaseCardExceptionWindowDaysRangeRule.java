package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredPurchaseCardExceptionWindowDaysRangeRule(
        int min,
        int max) implements TieredPurchaseCardExceptionRule {
    @Override
    public List<String> check(TieredPurchaseCardException item) {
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
