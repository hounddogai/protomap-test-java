package com.acme.finance.leasing.rightofuse.assignment;

public final class RightOfUseMetrics {
    private RightOfUseMetrics() {}

    /** Starts a right of use metric in status requested. */
    public static RightOfUseMetric newRightOfUseMetric(String code, String label) {
        return new RightOfUseMetric(code, label, false, "", 0.0, 0.0, RightOfUseMetricStatus.REQUESTED);
    }
}
