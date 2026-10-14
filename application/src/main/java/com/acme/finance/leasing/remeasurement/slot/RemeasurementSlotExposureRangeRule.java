package com.acme.finance.leasing.remeasurement.slot;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementSlotExposureRangeRule(double min, double max) implements RemeasurementSlotRule {
    @Override
    public List<String> check(RemeasurementSlot item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
