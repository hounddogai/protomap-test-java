package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBatchCodeLengthRule(int maxLength) implements ReceiptBatchRule {
    @Override
    public List<String> check(ReceiptBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
