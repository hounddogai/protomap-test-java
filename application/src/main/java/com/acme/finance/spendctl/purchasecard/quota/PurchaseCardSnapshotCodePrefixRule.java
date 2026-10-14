package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardSnapshotCodePrefixRule(String prefix) implements PurchaseCardSnapshotRule {
    @Override
    public List<String> check(PurchaseCardSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
