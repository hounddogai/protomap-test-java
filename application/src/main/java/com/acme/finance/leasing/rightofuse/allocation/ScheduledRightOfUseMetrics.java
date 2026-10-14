package com.acme.finance.leasing.rightofuse.allocation;

public final class ScheduledRightOfUseMetrics {
    private ScheduledRightOfUseMetrics() {}

    /** Starts a scheduled right of use metric in status planned. */
    public static ScheduledRightOfUseMetric newScheduledRightOfUseMetric(String code, String name) {
        return new ScheduledRightOfUseMetric(code, name, 0.0, "", "", "", 0.0, ScheduledRightOfUseMetricStatus.PLANNED);
    }
}
