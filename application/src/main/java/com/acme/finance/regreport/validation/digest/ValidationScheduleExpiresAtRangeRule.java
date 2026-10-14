package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record ValidationScheduleExpiresAtRangeRule(int min, int max) implements ValidationScheduleRule {
    @Override
    public List<String> check(ValidationSchedule item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
