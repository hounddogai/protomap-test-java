package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionMappingCodePrefixRule(String prefix) implements DistributionMappingRule {
    @Override
    public List<String> check(DistributionMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
