package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotCheckpointDurationMinutesRangeRule(
        int min,
        int max) implements ScheduledTaxLotCheckpointRule {
    @Override
    public List<String> check(ScheduledTaxLotCheckpoint item) {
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
