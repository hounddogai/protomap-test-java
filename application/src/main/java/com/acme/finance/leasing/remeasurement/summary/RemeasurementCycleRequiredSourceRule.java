package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementCycleRequiredSourceRule(String message) implements RemeasurementCycleRule {
    @Override
    public List<String> check(RemeasurementCycle item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
