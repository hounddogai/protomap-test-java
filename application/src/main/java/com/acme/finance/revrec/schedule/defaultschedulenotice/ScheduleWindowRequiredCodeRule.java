package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleWindowRequiredCodeRule(String message) implements ScheduleWindowRule {
    @Override
    public List<String> check(ScheduleWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
