package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingLeasePreferenceCodePrefixRule(String prefix) implements RollingLeasePreferenceRule {
    @Override
    public List<String> check(RollingLeasePreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
