package com.acme.finance.leasing.lease.exception;

public final class LeaseExceptions {
    private LeaseExceptions() {}

    /** Starts a lease exception in status new. */
    public static LeaseException newLeaseException(String code, String title) {
        return new LeaseException(code, title, 0, 0.0, 0.0, 0.0, "", LeaseExceptionStatus.NEW);
    }
}
