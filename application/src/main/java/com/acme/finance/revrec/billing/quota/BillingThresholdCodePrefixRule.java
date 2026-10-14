package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingThresholdCodePrefixRule(String prefix) implements BillingThresholdRule {
    @Override
    public List<String> check(BillingThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
