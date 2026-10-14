package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPolicyRequiredCodeRule(String message) implements PurchaseCardPolicyRule {
    @Override
    public List<String> check(PurchaseCardPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
