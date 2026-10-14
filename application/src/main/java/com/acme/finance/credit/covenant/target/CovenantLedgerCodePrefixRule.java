package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantLedgerCodePrefixRule(String prefix) implements CovenantLedgerRule {
    @Override
    public List<String> check(CovenantLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
