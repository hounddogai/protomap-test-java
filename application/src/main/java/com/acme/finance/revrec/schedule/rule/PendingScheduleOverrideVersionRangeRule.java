package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingScheduleOverrideVersionRangeRule(int min, int max) implements PendingScheduleOverrideRule {
    @Override
    public List<String> check(PendingScheduleOverride item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
