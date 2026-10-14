package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedRenewalEntryCodePrefixRule(String prefix) implements WeightedRenewalEntryRule {
    @Override
    public List<String> check(WeightedRenewalEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
