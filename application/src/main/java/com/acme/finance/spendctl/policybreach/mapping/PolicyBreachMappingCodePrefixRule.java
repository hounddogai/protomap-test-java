package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachMappingCodePrefixRule(String prefix) implements PolicyBreachMappingRule {
    @Override
    public List<String> check(PolicyBreachMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
