package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptRecordCodeLengthRule(int maxLength) implements ReceiptRecordRule {
    @Override
    public List<String> check(ReceiptRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
