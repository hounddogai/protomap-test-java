package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.List;

public record ScheduleItemRequiredCodeRule(String message) implements ScheduleItemRule {
    @Override
    public List<String> check(ScheduleItem item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
