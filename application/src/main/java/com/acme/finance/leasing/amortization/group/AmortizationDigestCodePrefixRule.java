package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationDigestCodePrefixRule(String prefix) implements AmortizationDigestRule {
    @Override
    public List<String> check(AmortizationDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
