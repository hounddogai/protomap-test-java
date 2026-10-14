package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementDraftRequiredCodeRule(String message) implements RemeasurementDraftRule {
    @Override
    public List<String> check(RemeasurementDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
