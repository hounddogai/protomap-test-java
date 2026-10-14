package com.acme.finance.spendctl.purchasecard.preference;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardEntryRequiredCodeRule(String message) implements PurchaseCardEntryRule {
    @Override
    public List<String> check(PurchaseCardEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
