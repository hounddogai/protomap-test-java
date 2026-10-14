package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleAssignmentRequiredCodeRule(String message) implements ScheduledScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduledScheduleAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
