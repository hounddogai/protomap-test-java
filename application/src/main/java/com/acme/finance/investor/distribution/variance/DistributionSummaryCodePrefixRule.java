package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionSummaryCodePrefixRule(String prefix) implements DistributionSummaryRule {
    @Override
    public List<String> check(DistributionSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
