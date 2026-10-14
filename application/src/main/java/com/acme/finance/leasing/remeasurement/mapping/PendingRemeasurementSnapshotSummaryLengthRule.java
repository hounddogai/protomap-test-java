package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementSnapshotSummaryLengthRule(int maxLength) implements PendingRemeasurementSnapshotRule {
    @Override
    public List<String> check(PendingRemeasurementSnapshot item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
