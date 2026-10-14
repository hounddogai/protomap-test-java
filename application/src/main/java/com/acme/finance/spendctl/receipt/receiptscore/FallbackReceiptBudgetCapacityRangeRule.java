package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptBudgetCapacityRangeRule(int min, int max) implements FallbackReceiptBudgetRule {
    @Override
    public List<String> check(FallbackReceiptBudget item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
