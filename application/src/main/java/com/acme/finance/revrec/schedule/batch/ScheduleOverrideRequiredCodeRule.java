package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleOverrideRequiredCodeRule(String message) implements ScheduleOverrideRule {
    @Override
    public List<String> check(ScheduleOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
