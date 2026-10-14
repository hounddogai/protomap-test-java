package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationSnapshotCodePrefixRule(String prefix) implements AmortizationSnapshotRule {
    @Override
    public List<String> check(AmortizationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
