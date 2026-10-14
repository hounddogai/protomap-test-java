package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record FilingSegmentBatchSizeRangeRule(int min, int max) implements FilingSegmentRule {
    @Override
    public List<String> check(FilingSegment item) {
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
