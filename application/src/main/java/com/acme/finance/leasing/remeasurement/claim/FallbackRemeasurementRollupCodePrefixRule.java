package com.acme.finance.leasing.remeasurement.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackRemeasurementRollupCodePrefixRule(String prefix) implements FallbackRemeasurementRollupRule {
    @Override
    public List<String> check(FallbackRemeasurementRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
