package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardTierCodePrefixRule(String prefix) implements PurchaseCardTierRule {
    @Override
    public List<String> check(PurchaseCardTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
