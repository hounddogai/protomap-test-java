package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record FilingProfileDurationMinutesRangeRule(int min, int max) implements FilingProfileRule {
    @Override
    public List<String> check(FilingProfile item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
