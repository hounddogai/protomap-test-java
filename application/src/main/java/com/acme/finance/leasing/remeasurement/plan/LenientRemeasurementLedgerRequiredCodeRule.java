package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementLedgerRequiredCodeRule(String message) implements LenientRemeasurementLedgerRule {
    @Override
    public List<String> check(LenientRemeasurementLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
