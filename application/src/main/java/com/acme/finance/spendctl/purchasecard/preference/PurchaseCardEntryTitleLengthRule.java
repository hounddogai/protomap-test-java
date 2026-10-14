package com.acme.finance.spendctl.purchasecard.preference;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardEntryTitleLengthRule(int maxLength) implements PurchaseCardEntryRule {
    @Override
    public List<String> check(PurchaseCardEntry item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
