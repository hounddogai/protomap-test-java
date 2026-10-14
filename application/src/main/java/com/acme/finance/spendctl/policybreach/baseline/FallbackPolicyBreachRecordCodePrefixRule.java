package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackPolicyBreachRecordCodePrefixRule(String prefix) implements FallbackPolicyBreachRecordRule {
    @Override
    public List<String> check(FallbackPolicyBreachRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
