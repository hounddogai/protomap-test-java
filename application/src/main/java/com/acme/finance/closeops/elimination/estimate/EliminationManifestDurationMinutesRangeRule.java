package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public record EliminationManifestDurationMinutesRangeRule(int min, int max) implements EliminationManifestRule {
    @Override
    public List<String> check(EliminationManifest item) {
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
