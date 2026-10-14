package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseRequestExposureRangeRule(
        double min,
        double max) implements ScheduledRightOfUseRequestRule {
    @Override
    public List<String> check(ScheduledRightOfUseRequest item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
