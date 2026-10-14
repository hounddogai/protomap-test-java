package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementAdjustmentCodePrefixRule(String prefix) implements RemeasurementAdjustmentRule {
    @Override
    public List<String> check(RemeasurementAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
