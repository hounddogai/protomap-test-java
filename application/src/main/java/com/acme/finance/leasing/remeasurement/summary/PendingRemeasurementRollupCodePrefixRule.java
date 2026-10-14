package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingRemeasurementRollupCodePrefixRule(String prefix) implements PendingRemeasurementRollupRule {
    @Override
    public List<String> check(PendingRemeasurementRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
