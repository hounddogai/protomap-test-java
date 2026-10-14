package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduleMilestoneCodeLengthRule(int maxLength) implements ScheduleMilestoneRule {
    @Override
    public List<String> check(ScheduleMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
