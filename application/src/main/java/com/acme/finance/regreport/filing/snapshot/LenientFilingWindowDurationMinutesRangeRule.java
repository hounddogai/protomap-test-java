package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingWindowDurationMinutesRangeRule(int min, int max) implements LenientFilingWindowRule {
    @Override
    public List<String> check(LenientFilingWindow item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
