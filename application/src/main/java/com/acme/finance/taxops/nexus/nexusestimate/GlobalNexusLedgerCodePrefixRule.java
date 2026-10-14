package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalNexusLedgerCodePrefixRule(String prefix) implements GlobalNexusLedgerRule {
    @Override
    public List<String> check(GlobalNexusLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
