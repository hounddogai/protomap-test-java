package com.acme.finance.fpna.allocation.rollup;

public final class ScheduledAllocationExceptions {
    private ScheduledAllocationExceptions() {}

    /** Starts a scheduled allocation exception in status created. */
    public static ScheduledAllocationException newScheduledAllocationException(String code, String title) {
        return new ScheduledAllocationException(
                code,
                title,
                "",
                "",
                0.0,
                false,
                ScheduledAllocationExceptionStatus.CREATED);
    }
}
