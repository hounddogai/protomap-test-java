package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictPlanVersionLedgerCodePrefixRule(String prefix) implements StrictPlanVersionLedgerRule {
    @Override
    public List<String> check(StrictPlanVersionLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
