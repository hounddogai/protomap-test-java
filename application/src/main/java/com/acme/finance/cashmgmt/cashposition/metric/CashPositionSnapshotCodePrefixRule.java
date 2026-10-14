package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionSnapshotCodePrefixRule(String prefix) implements CashPositionSnapshotRule {
    @Override
    public List<String> check(CashPositionSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
