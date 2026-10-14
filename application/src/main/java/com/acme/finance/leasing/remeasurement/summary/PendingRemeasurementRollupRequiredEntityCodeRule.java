package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingRemeasurementRollupRequiredEntityCodeRule(
        String message) implements PendingRemeasurementRollupRule {
    @Override
    public List<String> check(PendingRemeasurementRollup item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
