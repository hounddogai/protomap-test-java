package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.numbers.Numbers;

public final class SubmissionSnapshotPolicies {
    private SubmissionSnapshotPolicies() {}

    public static double submissionSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String submissionSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
