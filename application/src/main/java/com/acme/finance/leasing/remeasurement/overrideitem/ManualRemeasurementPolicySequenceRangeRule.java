package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualRemeasurementPolicySequenceRangeRule(int min, int max) implements ManualRemeasurementPolicyRule {
    @Override
    public List<String> check(ManualRemeasurementPolicy item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
