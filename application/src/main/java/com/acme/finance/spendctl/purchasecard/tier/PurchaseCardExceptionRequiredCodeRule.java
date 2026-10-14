package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardExceptionRequiredCodeRule(String message) implements PurchaseCardExceptionRule {
    @Override
    public List<String> check(PurchaseCardException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
