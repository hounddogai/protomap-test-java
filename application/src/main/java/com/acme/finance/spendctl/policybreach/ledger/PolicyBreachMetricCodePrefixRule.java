package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachMetricCodePrefixRule(String prefix) implements PolicyBreachMetricRule {
    @Override
    public List<String> check(PolicyBreachMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
