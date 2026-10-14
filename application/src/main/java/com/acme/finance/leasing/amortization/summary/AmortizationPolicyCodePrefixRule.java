package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationPolicyCodePrefixRule(String prefix) implements AmortizationPolicyRule {
    @Override
    public List<String> check(AmortizationPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
