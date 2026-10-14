package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementAssignmentCodePrefixRule(String prefix) implements RemeasurementAssignmentRule {
    @Override
    public List<String> check(RemeasurementAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
