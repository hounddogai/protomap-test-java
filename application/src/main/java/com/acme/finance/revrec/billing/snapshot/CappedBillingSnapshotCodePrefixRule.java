package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedBillingSnapshotCodePrefixRule(String prefix) implements CappedBillingSnapshotRule {
    @Override
    public List<String> check(CappedBillingSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
