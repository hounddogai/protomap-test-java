package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalCashPositionSnapshotCodePrefixRule(String prefix) implements GlobalCashPositionSnapshotRule {
    @Override
    public List<String> check(GlobalCashPositionSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
