package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleAssignmentCodeLengthRule(int maxLength) implements ScheduledScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduledScheduleAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
