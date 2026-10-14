package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientPolicyBreachTargetCodePrefixRule(String prefix) implements LenientPolicyBreachTargetRule {
    @Override
    public List<String> check(LenientPolicyBreachTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
