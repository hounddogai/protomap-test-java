package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRenewalAssignmentFloorValueRangeRule(
        double min,
        double max) implements ScheduledRenewalAssignmentRule {
    @Override
    public List<String> check(ScheduledRenewalAssignment item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
