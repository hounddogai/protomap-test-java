package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public record ReceiptPreferenceRequiredTitleRule(String message) implements ReceiptPreferenceRule {
    @Override
    public List<String> check(ReceiptPreference item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
