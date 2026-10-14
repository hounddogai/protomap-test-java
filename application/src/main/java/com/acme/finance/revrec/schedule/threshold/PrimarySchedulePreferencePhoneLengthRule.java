package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimarySchedulePreferencePhoneLengthRule(int maxLength) implements PrimarySchedulePreferenceRule {
    @Override
    public List<String> check(PrimarySchedulePreference item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
