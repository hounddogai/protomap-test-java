package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultScheduleMilestoneNotesLengthRule(int maxLength) implements DefaultScheduleMilestoneRule {
    @Override
    public List<String> check(DefaultScheduleMilestone item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
