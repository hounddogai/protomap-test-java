package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record PendingReceiptAllocationGraceDaysRangeRule(int min, int max) implements PendingReceiptAllocationRule {
    @Override
    public List<String> check(PendingReceiptAllocation item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
