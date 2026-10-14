package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record AllocationScheduleSequenceRangeRule(int min, int max) implements AllocationScheduleRule {
    @Override
    public List<String> check(AllocationSchedule item) {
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
