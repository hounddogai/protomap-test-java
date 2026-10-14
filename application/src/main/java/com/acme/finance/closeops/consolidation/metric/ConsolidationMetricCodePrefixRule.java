package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationMetricCodePrefixRule(String prefix) implements ConsolidationMetricRule {
    @Override
    public List<String> check(ConsolidationMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
