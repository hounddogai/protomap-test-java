package com.acme.finance.taxops.provision.exception;

public final class RegionalProvisionExceptions {
    private RegionalProvisionExceptions() {}

    /** Starts a regional provision exception in status draft. */
    public static RegionalProvisionException newRegionalProvisionException(String code, String label) {
        return new RegionalProvisionException(code, label, 0, 0.0, 0, "", "", RegionalProvisionExceptionStatus.DRAFT);
    }
}
