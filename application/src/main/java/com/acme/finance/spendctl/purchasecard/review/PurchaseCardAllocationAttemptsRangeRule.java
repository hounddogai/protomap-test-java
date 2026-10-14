package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAllocationAttemptsRangeRule(int min, int max) implements PurchaseCardAllocationRule {
    @Override
    public List<String> check(PurchaseCardAllocation item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
