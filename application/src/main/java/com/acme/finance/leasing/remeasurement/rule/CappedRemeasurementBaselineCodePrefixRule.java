package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedRemeasurementBaselineCodePrefixRule(String prefix) implements CappedRemeasurementBaselineRule {
    @Override
    public List<String> check(CappedRemeasurementBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
