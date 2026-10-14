package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementAuditCodePrefixRule(String prefix) implements RemeasurementAuditRule {
    @Override
    public List<String> check(RemeasurementAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
