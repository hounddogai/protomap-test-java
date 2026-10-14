package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record SchedulePreferenceRequiredCodeRule(String message) implements SchedulePreferenceRule {
    @Override
    public List<String> check(SchedulePreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
