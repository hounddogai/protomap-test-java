package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleScoreRequiredTitleRule(String message) implements ScheduleScoreRule {
    @Override
    public List<String> check(ScheduleScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
