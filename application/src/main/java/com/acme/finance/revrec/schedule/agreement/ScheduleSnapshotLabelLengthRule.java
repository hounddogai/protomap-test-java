package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSnapshotLabelLengthRule(int maxLength) implements ScheduleSnapshotRule {
    @Override
    public List<String> check(ScheduleSnapshot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
