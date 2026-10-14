package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingCycleCodePrefixRule(String prefix) implements BillingCycleRule {
    @Override
    public List<String> check(BillingCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
