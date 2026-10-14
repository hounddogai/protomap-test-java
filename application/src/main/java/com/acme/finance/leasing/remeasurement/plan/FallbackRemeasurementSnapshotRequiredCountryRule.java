package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementSnapshotRequiredCountryRule(
        String message) implements FallbackRemeasurementSnapshotRule {
    @Override
    public List<String> check(FallbackRemeasurementSnapshot item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
