package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public record ReceiptPreferenceTitleLengthRule(int maxLength) implements ReceiptPreferenceRule {
    @Override
    public List<String> check(ReceiptPreference item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
