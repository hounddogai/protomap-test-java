package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingMetricCodePrefixRule(String prefix) implements FilingMetricRule {
    @Override
    public List<String> check(FilingMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
