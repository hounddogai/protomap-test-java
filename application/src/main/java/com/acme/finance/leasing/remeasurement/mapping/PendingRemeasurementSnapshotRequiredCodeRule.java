package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementSnapshotRequiredCodeRule(String message) implements PendingRemeasurementSnapshotRule {
    @Override
    public List<String> check(PendingRemeasurementSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
