package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleSnapshotSummaryLengthRule(int maxLength) implements LegacyScheduleSnapshotRule {
    @Override
    public List<String> check(LegacyScheduleSnapshot item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
