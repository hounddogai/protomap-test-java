package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingRemeasurementMappingCodePrefixRule(String prefix) implements RollingRemeasurementMappingRule {
    @Override
    public List<String> check(RollingRemeasurementMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
