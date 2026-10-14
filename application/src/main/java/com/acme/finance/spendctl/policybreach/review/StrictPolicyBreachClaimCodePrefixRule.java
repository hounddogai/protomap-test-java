package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictPolicyBreachClaimCodePrefixRule(String prefix) implements StrictPolicyBreachClaimRule {
    @Override
    public List<String> check(StrictPolicyBreachClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
