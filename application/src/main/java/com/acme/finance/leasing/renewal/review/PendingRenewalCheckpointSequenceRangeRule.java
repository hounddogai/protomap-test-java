package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record PendingRenewalCheckpointSequenceRangeRule(int min, int max) implements PendingRenewalCheckpointRule {
    @Override
    public List<String> check(PendingRenewalCheckpoint item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
