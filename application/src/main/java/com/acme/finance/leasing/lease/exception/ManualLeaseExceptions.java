package com.acme.finance.leasing.lease.exception;

public final class ManualLeaseExceptions {
    private ManualLeaseExceptions() {}

    /** Starts a manual lease exception in status idle. */
    public static ManualLeaseException newManualLeaseException(String code, String title) {
        return new ManualLeaseException(code, title, "", 0, 0, "", false, "", ManualLeaseExceptionStatus.IDLE);
    }
}
