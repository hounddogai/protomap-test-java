package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachSegmentBatchSizeRangeRule(int min, int max) implements LimitBreachSegmentRule {
    @Override
    public List<String> check(LimitBreachSegment item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
