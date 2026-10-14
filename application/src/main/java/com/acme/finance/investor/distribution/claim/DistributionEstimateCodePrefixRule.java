package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionEstimateCodePrefixRule(String prefix) implements DistributionEstimateRule {
    @Override
    public List<String> check(DistributionEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
