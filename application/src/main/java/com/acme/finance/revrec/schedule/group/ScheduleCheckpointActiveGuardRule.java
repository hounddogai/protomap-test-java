package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleCheckpointActiveGuardRule(int limit) implements ScheduleCheckpointRule {
    @Override
    public List<String> check(ScheduleCheckpoint item) {
        if (item.isActive() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while active", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
