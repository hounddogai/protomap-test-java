package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleAssignmentNameLengthRule(int maxLength) implements ScheduledScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduledScheduleAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
