package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBatchRequiredTimezoneRule(String message) implements ReceiptBatchRule {
    @Override
    public List<String> check(ReceiptBatch item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
