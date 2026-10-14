package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record ReceiptVarianceCapacityRangeRule(int min, int max) implements ReceiptVarianceRule {
    @Override
    public List<String> check(ReceiptVariance item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
