package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantSnapshotCodePrefixRule(String prefix) implements CovenantSnapshotRule {
    @Override
    public List<String> check(CovenantSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
