package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record ReceiptSummaryQuantityRangeRule(int min, int max) implements ReceiptSummaryRule {
    @Override
    public List<String> check(ReceiptSummary item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
