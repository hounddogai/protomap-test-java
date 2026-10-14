package com.acme.finance.taxops.provision.agreement;

public final class ProvisionExceptions {
    private ProvisionExceptions() {}

    /** Starts a provision exception in status open. */
    public static ProvisionException newProvisionException(String code, String label) {
        return new ProvisionException(code, label, "", 0.0, 0.0, 0, 0.0, 0.0, 0, "", ProvisionExceptionStatus.OPEN);
    }
}
