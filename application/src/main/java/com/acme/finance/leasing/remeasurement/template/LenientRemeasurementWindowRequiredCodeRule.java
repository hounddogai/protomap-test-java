package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementWindowRequiredCodeRule(String message) implements LenientRemeasurementWindowRule {
    @Override
    public List<String> check(LenientRemeasurementWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
