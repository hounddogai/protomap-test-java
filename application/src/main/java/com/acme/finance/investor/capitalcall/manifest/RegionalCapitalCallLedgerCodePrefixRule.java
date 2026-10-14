package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalCapitalCallLedgerCodePrefixRule(String prefix) implements RegionalCapitalCallLedgerRule {
    @Override
    public List<String> check(RegionalCapitalCallLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
