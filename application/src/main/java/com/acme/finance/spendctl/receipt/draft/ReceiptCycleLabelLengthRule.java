package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record ReceiptCycleLabelLengthRule(int maxLength) implements ReceiptCycleRule {
    @Override
    public List<String> check(ReceiptCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
