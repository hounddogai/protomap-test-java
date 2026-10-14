package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleAssignmentRequiredGlAccountRule(
        String message) implements ScheduledScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduledScheduleAssignment item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
