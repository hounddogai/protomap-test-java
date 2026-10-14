package com.acme.finance.closeops.reconciliation.metric;

public final class ReconciliationExceptions {
    private ReconciliationExceptions() {}

    /** Starts a reconciliation exception in status planned. */
    public static ReconciliationException newReconciliationException(String code, String label) {
        return new ReconciliationException(
                code,
                label,
                0,
                false,
                0,
                "",
                "",
                0.0,
                false,
                ReconciliationExceptionStatus.PLANNED);
    }
}
