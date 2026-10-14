package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseAssignmentExposureRangeRule(
        double min,
        double max) implements ScheduledRightOfUseAssignmentRule {
    @Override
    public List<String> check(ScheduledRightOfUseAssignment item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
