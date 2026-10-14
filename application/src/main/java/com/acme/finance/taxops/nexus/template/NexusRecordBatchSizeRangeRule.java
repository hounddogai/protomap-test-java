package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record NexusRecordBatchSizeRangeRule(int min, int max) implements NexusRecordRule {
    @Override
    public List<String> check(NexusRecord item) {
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
