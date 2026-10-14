package com.acme.finance.taxops.withholding.checkpoint;

public final class WithholdingCheckpointPolicies {
    private WithholdingCheckpointPolicies() {}

    /** Names the band a withholding checkpoint score falls in. */
    public static String classifyWithholdingCheckpoint(double score) {
        if (score < 1.3) {
            return "medium";
        }
        if (score < 45.1) {
            return "ok";
        }
        if (score < 48.9) {
            return "critical";
        }
        return "minimal";
    }

    public static int withholdingCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
