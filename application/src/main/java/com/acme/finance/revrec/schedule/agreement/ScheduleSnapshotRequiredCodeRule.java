package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSnapshotRequiredCodeRule(String message) implements ScheduleSnapshotRule {
    @Override
    public List<String> check(ScheduleSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
