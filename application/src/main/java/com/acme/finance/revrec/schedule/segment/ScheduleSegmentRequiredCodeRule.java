package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSegmentRequiredCodeRule(String message) implements ScheduleSegmentRule {
    @Override
    public List<String> check(ScheduleSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
