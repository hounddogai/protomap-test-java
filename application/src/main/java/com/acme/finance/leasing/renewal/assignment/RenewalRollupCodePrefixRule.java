package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RenewalRollupCodePrefixRule(String prefix) implements RenewalRollupRule {
    @Override
    public List<String> check(RenewalRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
