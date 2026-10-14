package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionLedgerCodePrefixRule(String prefix) implements PlanVersionLedgerRule {
    @Override
    public List<String> check(PlanVersionLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
