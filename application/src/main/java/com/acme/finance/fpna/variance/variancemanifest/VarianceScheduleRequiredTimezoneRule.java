package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceScheduleRequiredTimezoneRule(String message) implements VarianceScheduleRule {
    @Override
    public List<String> check(VarianceSchedule item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
