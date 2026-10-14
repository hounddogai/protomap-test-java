package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardTierRequiredLabelRule(String message) implements FallbackPurchaseCardTierRule {
    @Override
    public List<String> check(FallbackPurchaseCardTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
