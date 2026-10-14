package com.acme.finance.spendctl.purchasecard.preference;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardEntryRegionLengthRule(int maxLength) implements PurchaseCardEntryRule {
    @Override
    public List<String> check(PurchaseCardEntry item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
