package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardProfileRequiredCodeRule(String message) implements PurchaseCardProfileRule {
    @Override
    public List<String> check(PurchaseCardProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
