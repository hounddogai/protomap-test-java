package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleAssignmentRequiredNameRule(String message) implements ScheduledScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduledScheduleAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
