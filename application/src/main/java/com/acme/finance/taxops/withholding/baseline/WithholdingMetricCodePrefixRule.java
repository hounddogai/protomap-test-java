package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingMetricCodePrefixRule(String prefix) implements WithholdingMetricRule {
    @Override
    public List<String> check(WithholdingMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
