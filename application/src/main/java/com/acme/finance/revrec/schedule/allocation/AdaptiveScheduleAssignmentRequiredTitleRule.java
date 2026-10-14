package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleAssignmentRequiredTitleRule(String message) implements AdaptiveScheduleAssignmentRule {
    @Override
    public List<String> check(AdaptiveScheduleAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
