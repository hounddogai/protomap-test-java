package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record StrictReceiptExceptionNameLengthRule(int maxLength) implements StrictReceiptExceptionRule {
    @Override
    public List<String> check(StrictReceiptException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
