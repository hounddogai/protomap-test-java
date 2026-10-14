package com.acme.finance.leasing.lease.slot;

public final class GlobalLeaseExceptions {
    private GlobalLeaseExceptions() {}

    /** Starts a global lease exception in status draft. */
    public static GlobalLeaseException newGlobalLeaseException(String code, String title) {
        return new GlobalLeaseException(code, title, 0.0, 0, 0, "", false, 0, 0, 0, GlobalLeaseExceptionStatus.DRAFT);
    }
}
