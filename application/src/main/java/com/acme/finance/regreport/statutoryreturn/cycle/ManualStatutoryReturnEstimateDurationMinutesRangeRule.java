package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnEstimateDurationMinutesRangeRule(
        int min,
        int max) implements ManualStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ManualStatutoryReturnEstimate item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
