package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record ReceiptExceptionRetriesRangeRule(int min, int max) implements ReceiptExceptionRule {
    @Override
    public List<String> check(ReceiptException item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
