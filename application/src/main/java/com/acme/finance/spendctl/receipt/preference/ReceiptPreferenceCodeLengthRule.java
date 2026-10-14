package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public record ReceiptPreferenceCodeLengthRule(int maxLength) implements ReceiptPreferenceRule {
    @Override
    public List<String> check(ReceiptPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
