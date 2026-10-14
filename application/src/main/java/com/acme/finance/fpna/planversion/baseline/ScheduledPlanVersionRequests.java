package com.acme.finance.fpna.planversion.baseline;

public final class ScheduledPlanVersionRequests {
    private ScheduledPlanVersionRequests() {}

    /** Starts a scheduled plan version request in status new. */
    public static ScheduledPlanVersionRequest newScheduledPlanVersionRequest(String code, String title) {
        return new ScheduledPlanVersionRequest(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                ScheduledPlanVersionRequestStatus.NEW);
    }
}
