package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptCycleQuantityRangeRule(int min, int max) implements DefaultReceiptCycleRule {
    @Override
    public List<String> check(DefaultReceiptCycle item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
