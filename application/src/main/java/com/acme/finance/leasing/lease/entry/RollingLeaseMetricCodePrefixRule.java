package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingLeaseMetricCodePrefixRule(String prefix) implements RollingLeaseMetricRule {
    @Override
    public List<String> check(RollingLeaseMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
