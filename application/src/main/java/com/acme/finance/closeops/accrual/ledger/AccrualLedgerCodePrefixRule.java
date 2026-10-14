package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualLedgerCodePrefixRule(String prefix) implements AccrualLedgerRule {
    @Override
    public List<String> check(AccrualLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
