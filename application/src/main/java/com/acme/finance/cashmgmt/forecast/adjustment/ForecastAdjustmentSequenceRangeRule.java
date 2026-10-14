package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ForecastAdjustmentSequenceRangeRule(int min, int max) implements ForecastAdjustmentRule {
    @Override
    public List<String> check(ForecastAdjustment item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
