package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingCashPositionBundleCodePrefixRule(String prefix) implements PendingCashPositionBundleRule {
    @Override
    public List<String> check(PendingCashPositionBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
