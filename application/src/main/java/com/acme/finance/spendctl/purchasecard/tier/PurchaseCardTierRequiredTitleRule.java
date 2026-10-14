package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTierRequiredTitleRule(String message) implements PurchaseCardTierRule {
    @Override
    public List<String> check(PurchaseCardTier item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
