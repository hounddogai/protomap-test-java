package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepForecastCreatedAtRangeRule(int min, int max) implements PrimarySweepForecastRule {
    @Override
    public List<String> check(PrimarySweepForecast item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
