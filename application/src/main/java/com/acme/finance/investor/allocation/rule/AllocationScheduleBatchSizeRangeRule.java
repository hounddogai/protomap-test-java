package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record AllocationScheduleBatchSizeRangeRule(int min, int max) implements AllocationScheduleRule {
    @Override
    public List<String> check(AllocationSchedule item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
