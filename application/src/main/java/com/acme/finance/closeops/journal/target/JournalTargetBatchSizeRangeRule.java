package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record JournalTargetBatchSizeRangeRule(int min, int max) implements JournalTargetRule {
    @Override
    public List<String> check(JournalTarget item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
