package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyScheduleSnapshotPolicies {
    private LegacyScheduleSnapshotPolicies() {}

    public static String legacyScheduleSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double legacyScheduleSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
