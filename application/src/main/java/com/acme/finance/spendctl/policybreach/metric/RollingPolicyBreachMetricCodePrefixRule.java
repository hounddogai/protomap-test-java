package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingPolicyBreachMetricCodePrefixRule(String prefix) implements RollingPolicyBreachMetricRule {
    @Override
    public List<String> check(RollingPolicyBreachMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
