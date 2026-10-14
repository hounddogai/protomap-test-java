package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementSnapshotRequiredNameRule(String message) implements RemeasurementSnapshotRule {
    @Override
    public List<String> check(RemeasurementSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
