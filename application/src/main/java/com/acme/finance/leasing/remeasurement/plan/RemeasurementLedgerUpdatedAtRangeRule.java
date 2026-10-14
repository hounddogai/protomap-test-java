package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementLedgerUpdatedAtRangeRule(int min, int max) implements RemeasurementLedgerRule {
    @Override
    public List<String> check(RemeasurementLedger item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
