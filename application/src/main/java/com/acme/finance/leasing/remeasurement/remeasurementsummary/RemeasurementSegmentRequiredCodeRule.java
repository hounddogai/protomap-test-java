package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementSegmentRequiredCodeRule(String message) implements RemeasurementSegmentRule {
    @Override
    public List<String> check(RemeasurementSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
