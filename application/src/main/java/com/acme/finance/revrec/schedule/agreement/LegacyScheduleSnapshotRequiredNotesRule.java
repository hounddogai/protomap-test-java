package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleSnapshotRequiredNotesRule(String message) implements LegacyScheduleSnapshotRule {
    @Override
    public List<String> check(LegacyScheduleSnapshot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
