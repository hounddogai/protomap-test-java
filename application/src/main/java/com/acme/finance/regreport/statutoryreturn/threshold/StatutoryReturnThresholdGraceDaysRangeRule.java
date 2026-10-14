package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnThresholdGraceDaysRangeRule(int min, int max) implements StatutoryReturnThresholdRule {
    @Override
    public List<String> check(StatutoryReturnThreshold item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
