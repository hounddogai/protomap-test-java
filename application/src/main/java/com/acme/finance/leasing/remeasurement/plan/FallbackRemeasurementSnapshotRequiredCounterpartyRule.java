package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementSnapshotRequiredCounterpartyRule(
        String message) implements FallbackRemeasurementSnapshotRule {
    @Override
    public List<String> check(FallbackRemeasurementSnapshot item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
