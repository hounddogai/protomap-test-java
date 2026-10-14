package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackRenewalPolicyCodePrefixRule(String prefix) implements FallbackRenewalPolicyRule {
    @Override
    public List<String> check(FallbackRenewalPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
