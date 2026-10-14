package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public record ReceiptExceptionCodeLengthRule(int maxLength) implements ReceiptExceptionRule {
    @Override
    public List<String> check(ReceiptException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
