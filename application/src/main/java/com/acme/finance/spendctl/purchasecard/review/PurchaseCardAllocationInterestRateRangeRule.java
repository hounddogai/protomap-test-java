package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAllocationInterestRateRangeRule(
        double min,
        double max) implements PurchaseCardAllocationRule {
    @Override
    public List<String> check(PurchaseCardAllocation item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
