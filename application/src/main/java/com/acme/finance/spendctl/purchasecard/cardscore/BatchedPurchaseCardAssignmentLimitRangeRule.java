package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAssignmentLimitRangeRule(
        int min,
        int max) implements BatchedPurchaseCardAssignmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAssignment item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
