package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardTierRequiredContactEmailRule(String message) implements FallbackPurchaseCardTierRule {
    @Override
    public List<String> check(FallbackPurchaseCardTier item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
