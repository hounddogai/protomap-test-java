package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimarySchedulePreferenceRequiredTitleRule(String message) implements PrimarySchedulePreferenceRule {
    @Override
    public List<String> check(PrimarySchedulePreference item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
