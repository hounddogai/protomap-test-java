package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementWindowRevisionRangeRule(int min, int max) implements LenientRemeasurementWindowRule {
    @Override
    public List<String> check(LenientRemeasurementWindow item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
