package com.acme.finance.closeops.reconciliation.cycle;

public final class LenientReconciliationSummaries {
    private LenientReconciliationSummaries() {}

    /** Starts a lenient reconciliation summary in status created. */
    public static LenientReconciliationSummary newLenientReconciliationSummary(String code, String label) {
        return new LenientReconciliationSummary(
                code,
                label,
                0.0,
                0,
                0,
                false,
                0,
                0.0,
                LenientReconciliationSummaryStatus.CREATED);
    }
}
