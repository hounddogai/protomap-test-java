package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackSweepLedgerCodePrefixRule(String prefix) implements FallbackSweepLedgerRule {
    @Override
    public List<String> check(FallbackSweepLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
