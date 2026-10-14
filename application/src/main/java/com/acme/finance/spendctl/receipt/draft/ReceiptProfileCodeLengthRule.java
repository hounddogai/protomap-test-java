package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record ReceiptProfileCodeLengthRule(int maxLength) implements ReceiptProfileRule {
    @Override
    public List<String> check(ReceiptProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
