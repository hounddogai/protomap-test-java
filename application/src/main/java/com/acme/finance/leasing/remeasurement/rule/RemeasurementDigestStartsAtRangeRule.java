package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementDigestStartsAtRangeRule(int min, int max) implements RemeasurementDigestRule {
    @Override
    public List<String> check(RemeasurementDigest item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
