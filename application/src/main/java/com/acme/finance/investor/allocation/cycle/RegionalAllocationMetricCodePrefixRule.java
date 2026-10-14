package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalAllocationMetricCodePrefixRule(String prefix) implements RegionalAllocationMetricRule {
    @Override
    public List<String> check(RegionalAllocationMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
