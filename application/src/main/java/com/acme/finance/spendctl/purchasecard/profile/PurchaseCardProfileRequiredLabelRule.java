package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardProfileRequiredLabelRule(String message) implements PurchaseCardProfileRule {
    @Override
    public List<String> check(PurchaseCardProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
