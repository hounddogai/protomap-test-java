package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedAmortizationOverrideCodePrefixRule(String prefix) implements WeightedAmortizationOverrideRule {
    @Override
    public List<String> check(WeightedAmortizationOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
