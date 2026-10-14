package com.acme.finance.leasing.remeasurement.slot;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementSlotDurationMinutesRangeRule(int min, int max) implements RemeasurementSlotRule {
    @Override
    public List<String> check(RemeasurementSlot item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
