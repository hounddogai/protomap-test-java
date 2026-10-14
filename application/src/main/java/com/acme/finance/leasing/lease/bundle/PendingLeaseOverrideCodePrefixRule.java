package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingLeaseOverrideCodePrefixRule(String prefix) implements PendingLeaseOverrideRule {
    @Override
    public List<String> check(PendingLeaseOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
