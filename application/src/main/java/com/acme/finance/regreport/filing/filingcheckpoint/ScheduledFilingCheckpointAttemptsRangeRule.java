package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingCheckpointAttemptsRangeRule(int min, int max) implements ScheduledFilingCheckpointRule {
    @Override
    public List<String> check(ScheduledFilingCheckpoint item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
