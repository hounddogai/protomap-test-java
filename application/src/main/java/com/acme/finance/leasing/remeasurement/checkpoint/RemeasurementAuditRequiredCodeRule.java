package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAuditRequiredCodeRule(String message) implements RemeasurementAuditRule {
    @Override
    public List<String> check(RemeasurementAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
