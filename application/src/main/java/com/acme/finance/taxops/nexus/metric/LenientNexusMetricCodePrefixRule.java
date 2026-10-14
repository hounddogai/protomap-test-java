package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientNexusMetricCodePrefixRule(String prefix) implements LenientNexusMetricRule {
    @Override
    public List<String> check(LenientNexusMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
