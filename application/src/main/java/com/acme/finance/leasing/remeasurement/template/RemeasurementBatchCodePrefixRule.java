package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementBatchCodePrefixRule(String prefix) implements RemeasurementBatchRule {
    @Override
    public List<String> check(RemeasurementBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
