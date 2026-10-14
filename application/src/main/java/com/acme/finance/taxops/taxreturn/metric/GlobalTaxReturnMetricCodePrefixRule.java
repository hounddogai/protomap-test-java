package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalTaxReturnMetricCodePrefixRule(String prefix) implements GlobalTaxReturnMetricRule {
    @Override
    public List<String> check(GlobalTaxReturnMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
