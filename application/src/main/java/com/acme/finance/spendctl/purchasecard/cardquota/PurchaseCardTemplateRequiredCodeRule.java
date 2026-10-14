package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTemplateRequiredCodeRule(String message) implements PurchaseCardTemplateRule {
    @Override
    public List<String> check(PurchaseCardTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
