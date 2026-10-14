package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.List;

public record ScheduleItemRequiredTitleRule(String message) implements ScheduleItemRule {
    @Override
    public List<String> check(ScheduleItem item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
