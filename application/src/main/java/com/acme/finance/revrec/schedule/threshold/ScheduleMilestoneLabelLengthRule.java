package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMilestoneLabelLengthRule(int maxLength) implements ScheduleMilestoneRule {
    @Override
    public List<String> check(ScheduleMilestone item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
