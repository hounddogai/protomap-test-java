package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementPreferenceRequiredLedgerCodeRule(String message) implements RemeasurementPreferenceRule {
    @Override
    public List<String> check(RemeasurementPreference item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
