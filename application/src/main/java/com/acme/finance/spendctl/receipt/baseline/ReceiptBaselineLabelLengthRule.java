package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBaselineLabelLengthRule(int maxLength) implements ReceiptBaselineRule {
    @Override
    public List<String> check(ReceiptBaseline item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
