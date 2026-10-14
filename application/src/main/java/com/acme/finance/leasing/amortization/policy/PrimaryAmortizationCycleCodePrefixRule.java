package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryAmortizationCycleCodePrefixRule(String prefix) implements PrimaryAmortizationCycleRule {
    @Override
    public List<String> check(PrimaryAmortizationCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
