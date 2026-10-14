package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingFilingMetricCodePrefixRule(String prefix) implements RollingFilingMetricRule {
    @Override
    public List<String> check(RollingFilingMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
