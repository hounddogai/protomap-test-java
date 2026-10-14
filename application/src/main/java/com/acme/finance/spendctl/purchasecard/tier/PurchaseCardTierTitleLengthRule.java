package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTierTitleLengthRule(int maxLength) implements PurchaseCardTierRule {
    @Override
    public List<String> check(PurchaseCardTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
