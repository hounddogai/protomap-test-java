package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardTierCodeLengthRule(int maxLength) implements FallbackPurchaseCardTierRule {
    @Override
    public List<String> check(FallbackPurchaseCardTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
