package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPurchaseCardAllocationCodePrefixRule(
        String prefix) implements WeightedPurchaseCardAllocationRule {
    @Override
    public List<String> check(WeightedPurchaseCardAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
