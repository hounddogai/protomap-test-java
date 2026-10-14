package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementLedgerRequiredDescriptionRule(String message) implements RemeasurementLedgerRule {
    @Override
    public List<String> check(RemeasurementLedger item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
