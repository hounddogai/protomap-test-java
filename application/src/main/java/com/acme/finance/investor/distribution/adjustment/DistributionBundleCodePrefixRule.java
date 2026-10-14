package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionBundleCodePrefixRule(String prefix) implements DistributionBundleRule {
    @Override
    public List<String> check(DistributionBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
