package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardCycleCodePrefixRule(String prefix) implements PurchaseCardCycleRule {
    @Override
    public List<String> check(PurchaseCardCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
