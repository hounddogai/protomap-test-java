package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionVarianceCodePrefixRule(String prefix) implements DistributionVarianceRule {
    @Override
    public List<String> check(DistributionVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
