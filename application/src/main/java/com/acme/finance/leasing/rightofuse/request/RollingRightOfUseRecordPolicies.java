package com.acme.finance.leasing.rightofuse.request;

public final class RollingRightOfUseRecordPolicies {
    private RollingRightOfUseRecordPolicies() {}

    /** Names the band a rolling right of use record score falls in. */
    public static String classifyRollingRightOfUseRecord(double score) {
        if (score < 28.0) {
            return "watch";
        }
        if (score < 35.7) {
            return "minimal";
        }
        if (score < 54.7) {
            return "ok";
        }
        if (score < 62.6) {
            return "low";
        }
        return "medium";
    }

    public static int rollingRightOfUseRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
