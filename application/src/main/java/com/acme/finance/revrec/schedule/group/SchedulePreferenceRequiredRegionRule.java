package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record SchedulePreferenceRequiredRegionRule(String message) implements SchedulePreferenceRule {
    @Override
    public List<String> check(SchedulePreference item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
