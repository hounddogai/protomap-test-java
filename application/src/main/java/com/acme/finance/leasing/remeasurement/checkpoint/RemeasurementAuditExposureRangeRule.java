package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementAuditExposureRangeRule(double min, double max) implements RemeasurementAuditRule {
    @Override
    public List<String> check(RemeasurementAudit item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
