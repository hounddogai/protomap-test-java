package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultPurchaseCardPreferenceCostCenterLengthRule(
        int maxLength) implements DefaultPurchaseCardPreferenceRule {
    @Override
    public List<String> check(DefaultPurchaseCardPreference item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
