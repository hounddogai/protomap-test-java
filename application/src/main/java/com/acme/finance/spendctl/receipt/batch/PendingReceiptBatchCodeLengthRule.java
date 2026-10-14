package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public record PendingReceiptBatchCodeLengthRule(int maxLength) implements PendingReceiptBatchRule {
    @Override
    public List<String> check(PendingReceiptBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
