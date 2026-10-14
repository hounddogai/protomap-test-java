package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementSegmentUpdatedAtRangeRule(int min, int max) implements RemeasurementSegmentRule {
    @Override
    public List<String> check(RemeasurementSegment item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
