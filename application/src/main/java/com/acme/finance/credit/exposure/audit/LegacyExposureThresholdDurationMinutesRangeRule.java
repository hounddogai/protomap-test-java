package com.acme.finance.credit.exposure.audit;

import java.util.ArrayList;
import java.util.List;

public record LegacyExposureThresholdDurationMinutesRangeRule(int min, int max) implements LegacyExposureThresholdRule {
    @Override
    public List<String> check(LegacyExposureThreshold item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
