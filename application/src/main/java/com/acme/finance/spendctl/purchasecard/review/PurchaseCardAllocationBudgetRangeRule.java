package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAllocationBudgetRangeRule(double min, double max) implements PurchaseCardAllocationRule {
    @Override
    public List<String> check(PurchaseCardAllocation item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
