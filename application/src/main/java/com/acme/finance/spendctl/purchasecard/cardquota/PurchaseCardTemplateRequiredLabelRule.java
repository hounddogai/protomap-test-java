package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTemplateRequiredLabelRule(String message) implements PurchaseCardTemplateRule {
    @Override
    public List<String> check(PurchaseCardTemplate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
