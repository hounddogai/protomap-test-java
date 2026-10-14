package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementWindowRequiredNameRule(String message) implements LenientRemeasurementWindowRule {
    @Override
    public List<String> check(LenientRemeasurementWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
