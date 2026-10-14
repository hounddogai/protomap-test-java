package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public record PendingReceiptBatchRequiredCodeRule(String message) implements PendingReceiptBatchRule {
    @Override
    public List<String> check(PendingReceiptBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
