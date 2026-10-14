package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictLeaseBaselineCodePrefixRule(String prefix) implements StrictLeaseBaselineRule {
    @Override
    public List<String> check(StrictLeaseBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
