package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedPolicyBreachMappingCodePrefixRule(String prefix) implements WeightedPolicyBreachMappingRule {
    @Override
    public List<String> check(WeightedPolicyBreachMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
