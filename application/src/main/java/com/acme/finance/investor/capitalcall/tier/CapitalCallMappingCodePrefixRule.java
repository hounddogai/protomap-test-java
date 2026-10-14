package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallMappingCodePrefixRule(String prefix) implements CapitalCallMappingRule {
    @Override
    public List<String> check(CapitalCallMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
