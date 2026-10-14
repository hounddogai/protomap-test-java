package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LeaseBatchCodePrefixRule(String prefix) implements LeaseBatchRule {
    @Override
    public List<String> check(LeaseBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
