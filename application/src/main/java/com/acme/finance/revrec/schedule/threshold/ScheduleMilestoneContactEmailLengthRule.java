package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMilestoneContactEmailLengthRule(int maxLength) implements ScheduleMilestoneRule {
    @Override
    public List<String> check(ScheduleMilestone item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
