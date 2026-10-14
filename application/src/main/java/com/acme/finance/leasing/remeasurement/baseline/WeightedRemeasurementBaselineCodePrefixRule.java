package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedRemeasurementBaselineCodePrefixRule(String prefix) implements WeightedRemeasurementBaselineRule {
    @Override
    public List<String> check(WeightedRemeasurementBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
