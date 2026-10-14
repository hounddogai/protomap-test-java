package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementTargetExpiresAtRangeRule(int min, int max) implements RemeasurementTargetRule {
    @Override
    public List<String> check(RemeasurementTarget item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
