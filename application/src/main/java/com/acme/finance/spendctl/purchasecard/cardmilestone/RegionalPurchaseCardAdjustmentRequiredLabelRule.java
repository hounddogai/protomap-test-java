package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardAdjustmentRequiredLabelRule(
        String message) implements RegionalPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(RegionalPurchaseCardAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
