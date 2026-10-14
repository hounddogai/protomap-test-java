package com.acme.finance.leasing.lease.exception;

public final class ScheduledLeaseEstimates {
    private ScheduledLeaseEstimates() {}

    /** Starts a scheduled lease estimate in status requested. */
    public static ScheduledLeaseEstimate newScheduledLeaseEstimate(String code, String label) {
        return new ScheduledLeaseEstimate(
                code,
                label,
                "",
                0,
                "",
                "",
                "",
                0.0,
                0.0,
                false,
                ScheduledLeaseEstimateStatus.REQUESTED);
    }
}
