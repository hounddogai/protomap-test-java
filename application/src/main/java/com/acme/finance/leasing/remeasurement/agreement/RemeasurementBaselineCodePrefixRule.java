package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementBaselineCodePrefixRule(String prefix) implements RemeasurementBaselineRule {
    @Override
    public List<String> check(RemeasurementBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
