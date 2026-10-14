package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualPolicyCodePrefixRule(String prefix) implements AccrualPolicyRule {
    @Override
    public List<String> check(AccrualPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
