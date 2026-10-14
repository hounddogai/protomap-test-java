package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScheduleRollupSegmentLengthRule(int maxLength) implements ScheduleRollupRule {
    @Override
    public List<String> check(ScheduleRollup item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
