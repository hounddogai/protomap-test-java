package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnBundleDurationMinutesRangeRule(
        int min,
        int max) implements SeasonalStatutoryReturnBundleRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnBundle item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
