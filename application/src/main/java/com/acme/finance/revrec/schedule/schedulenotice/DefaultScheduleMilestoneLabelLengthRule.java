package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultScheduleMilestoneLabelLengthRule(int maxLength) implements DefaultScheduleMilestoneRule {
    @Override
    public List<String> check(DefaultScheduleMilestone item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
