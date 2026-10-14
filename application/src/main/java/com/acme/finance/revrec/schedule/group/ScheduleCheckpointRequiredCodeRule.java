package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleCheckpointRequiredCodeRule(String message) implements ScheduleCheckpointRule {
    @Override
    public List<String> check(ScheduleCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
