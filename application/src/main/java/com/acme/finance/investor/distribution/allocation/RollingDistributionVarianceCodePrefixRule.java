package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingDistributionVarianceCodePrefixRule(String prefix) implements RollingDistributionVarianceRule {
    @Override
    public List<String> check(RollingDistributionVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
