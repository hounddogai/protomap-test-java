package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementForecastScoreRangeRule(
        double min,
        double max) implements LenientRemeasurementForecastRule {
    @Override
    public List<String> check(LenientRemeasurementForecast item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
