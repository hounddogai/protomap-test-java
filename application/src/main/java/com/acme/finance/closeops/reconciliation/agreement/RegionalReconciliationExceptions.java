package com.acme.finance.closeops.reconciliation.agreement;

public final class RegionalReconciliationExceptions {
    private RegionalReconciliationExceptions() {}

    /** Starts a regional reconciliation exception in status created. */
    public static RegionalReconciliationException newRegionalReconciliationException(String code, String name) {
        return new RegionalReconciliationException(
                code,
                name,
                0,
                0.0,
                0.0,
                0,
                0,
                0,
                RegionalReconciliationExceptionStatus.CREATED);
    }
}
