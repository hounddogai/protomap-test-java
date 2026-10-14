package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingCheckpointCeilingRangeRule(
        double min,
        double max) implements ScheduledFilingCheckpointRule {
    @Override
    public List<String> check(ScheduledFilingCheckpoint item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
