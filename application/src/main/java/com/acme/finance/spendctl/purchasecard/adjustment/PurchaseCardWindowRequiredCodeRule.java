package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardWindowRequiredCodeRule(String message) implements PurchaseCardWindowRule {
    @Override
    public List<String> check(PurchaseCardWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
