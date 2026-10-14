package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedRightOfUseMetricCodePrefixRule(String prefix) implements WeightedRightOfUseMetricRule {
    @Override
    public List<String> check(WeightedRightOfUseMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
