package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledNexusLedgerCodePrefixRule(String prefix) implements ScheduledNexusLedgerRule {
    @Override
    public List<String> check(ScheduledNexusLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
