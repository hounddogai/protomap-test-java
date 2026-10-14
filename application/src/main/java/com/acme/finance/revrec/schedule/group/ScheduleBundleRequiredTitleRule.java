package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBundleRequiredTitleRule(String message) implements ScheduleBundleRule {
    @Override
    public List<String> check(ScheduleBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
