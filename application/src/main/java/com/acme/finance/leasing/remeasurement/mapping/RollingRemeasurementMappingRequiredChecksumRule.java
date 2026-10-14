package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementMappingRequiredChecksumRule(
        String message) implements RollingRemeasurementMappingRule {
    @Override
    public List<String> check(RollingRemeasurementMapping item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
