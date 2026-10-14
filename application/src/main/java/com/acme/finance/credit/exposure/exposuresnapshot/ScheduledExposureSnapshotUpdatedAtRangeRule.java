package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureSnapshotUpdatedAtRangeRule(int min, int max) implements ScheduledExposureSnapshotRule {
    @Override
    public List<String> check(ScheduledExposureSnapshot item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
