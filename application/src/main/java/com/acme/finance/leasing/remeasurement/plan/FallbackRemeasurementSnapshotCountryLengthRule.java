package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementSnapshotCountryLengthRule(
        int maxLength) implements FallbackRemeasurementSnapshotRule {
    @Override
    public List<String> check(FallbackRemeasurementSnapshot item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
