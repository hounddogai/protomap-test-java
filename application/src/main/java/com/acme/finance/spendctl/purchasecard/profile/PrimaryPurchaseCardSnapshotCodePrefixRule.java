package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryPurchaseCardSnapshotCodePrefixRule(String prefix) implements PrimaryPurchaseCardSnapshotRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
