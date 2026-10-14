package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardBaselineRequiredUnitRule(String message) implements PurchaseCardBaselineRule {
    @Override
    public List<String> check(PurchaseCardBaseline item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
