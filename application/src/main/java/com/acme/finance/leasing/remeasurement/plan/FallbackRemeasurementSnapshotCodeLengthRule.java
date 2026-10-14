package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementSnapshotCodeLengthRule(int maxLength) implements FallbackRemeasurementSnapshotRule {
    @Override
    public List<String> check(FallbackRemeasurementSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
