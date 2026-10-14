package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementProfileRequiredLabelRule(String message) implements RemeasurementProfileRule {
    @Override
    public List<String> check(RemeasurementProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
