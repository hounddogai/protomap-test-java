package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalFilingSnapshotPolicies {
    private GlobalFilingSnapshotPolicies() {}

    public static double globalFilingSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a global filing snapshot score falls in. */
    public static String classifyGlobalFilingSnapshot(double score) {
        if (score < 35.4) {
            return "ok";
        }
        if (score < 81.9) {
            return "medium";
        }
        return "low";
    }

    public static int globalFilingSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
