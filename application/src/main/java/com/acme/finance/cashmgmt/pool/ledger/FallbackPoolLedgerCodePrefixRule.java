package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackPoolLedgerCodePrefixRule(String prefix) implements FallbackPoolLedgerRule {
    @Override
    public List<String> check(FallbackPoolLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
