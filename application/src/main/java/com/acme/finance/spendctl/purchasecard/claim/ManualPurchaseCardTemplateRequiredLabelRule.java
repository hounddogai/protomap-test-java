package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardTemplateRequiredLabelRule(String message) implements ManualPurchaseCardTemplateRule {
    @Override
    public List<String> check(ManualPurchaseCardTemplate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
