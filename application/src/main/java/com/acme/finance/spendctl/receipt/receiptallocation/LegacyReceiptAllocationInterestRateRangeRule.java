package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record LegacyReceiptAllocationInterestRateRangeRule(
        double min,
        double max) implements LegacyReceiptAllocationRule {
    @Override
    public List<String> check(LegacyReceiptAllocation item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
