package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveValidationScheduleFloorValueRangeRule(
        double min,
        double max) implements AdaptiveValidationScheduleRule {
    @Override
    public List<String> check(AdaptiveValidationSchedule item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
