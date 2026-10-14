package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualLeaseBaselineCodePrefixRule(String prefix) implements ManualLeaseBaselineRule {
    @Override
    public List<String> check(ManualLeaseBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
