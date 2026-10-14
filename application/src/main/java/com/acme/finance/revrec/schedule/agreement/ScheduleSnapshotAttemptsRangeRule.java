package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSnapshotAttemptsRangeRule(int min, int max) implements ScheduleSnapshotRule {
    @Override
    public List<String> check(ScheduleSnapshot item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
