package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementRollupRequiredCodeRule(String message) implements LenientRemeasurementRollupRule {
    @Override
    public List<String> check(LenientRemeasurementRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
