package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualBillingPolicyCodePrefixRule(String prefix) implements ManualBillingPolicyRule {
    @Override
    public List<String> check(ManualBillingPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
