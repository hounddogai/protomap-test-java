package com.acme.finance.taxops.provision.provisionexception;

public final class CappedProvisionExceptions {
    private CappedProvisionExceptions() {}

    /** Starts a capped provision exception in status open. */
    public static CappedProvisionException newCappedProvisionException(String code, String title) {
        return new CappedProvisionException(
                code,
                title,
                0.0,
                "",
                false,
                0.0,
                0.0,
                0,
                0.0,
                0.0,
                CappedProvisionExceptionStatus.OPEN);
    }
}
