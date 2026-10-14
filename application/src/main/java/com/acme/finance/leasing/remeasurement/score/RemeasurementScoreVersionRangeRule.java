package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementScoreVersionRangeRule(int min, int max) implements RemeasurementScoreRule {
    @Override
    public List<String> check(RemeasurementScore item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
