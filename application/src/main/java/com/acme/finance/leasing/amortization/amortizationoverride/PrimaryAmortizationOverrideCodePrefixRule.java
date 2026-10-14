package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryAmortizationOverrideCodePrefixRule(String prefix) implements PrimaryAmortizationOverrideRule {
    @Override
    public List<String> check(PrimaryAmortizationOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
