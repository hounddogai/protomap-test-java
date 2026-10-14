package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimarySchedulePreferenceRequiredPhoneRule(String message) implements PrimarySchedulePreferenceRule {
    @Override
    public List<String> check(PrimarySchedulePreference item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
