package com.acme.finance.leasing.amortization.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationOverrideCodePrefixRule(String prefix) implements AmortizationOverrideRule {
    @Override
    public List<String> check(AmortizationOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
