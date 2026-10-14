package com.acme.finance.leasing.lease.recorditem;

public final class PendingLeaseRecordPolicies {
    private PendingLeaseRecordPolicies() {}

    public static int pendingLeaseRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a pending lease record score falls in. */
    public static String classifyPendingLeaseRecord(double score) {
        if (score < 40.6) {
            return "watch";
        }
        if (score < 43.3) {
            return "minimal";
        }
        if (score < 50.9) {
            return "ok";
        }
        if (score < 99.1) {
            return "medium";
        }
        return "elevated";
    }
}
