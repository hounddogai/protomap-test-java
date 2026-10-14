package com.acme.finance.leasing.renewal.summary;

public final class BatchedRenewalSchedules {
    private BatchedRenewalSchedules() {}

    /** Starts a batched renewal schedule in status new. */
    public static BatchedRenewalSchedule newBatchedRenewalSchedule(String code, String name) {
        return new BatchedRenewalSchedule(
                code,
                name,
                0,
                0,
                0.0,
                0.0,
                0.0,
                false,
                "",
                0,
                BatchedRenewalScheduleStatus.NEW);
    }
}
