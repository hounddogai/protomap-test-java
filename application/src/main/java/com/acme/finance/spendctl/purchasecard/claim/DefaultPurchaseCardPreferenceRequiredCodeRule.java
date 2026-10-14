package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultPurchaseCardPreferenceRequiredCodeRule(
        String message) implements DefaultPurchaseCardPreferenceRule {
    @Override
    public List<String> check(DefaultPurchaseCardPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
