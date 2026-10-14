package com.acme.finance.closeops.reconciliation.cycle;

public final class GlobalReconciliationSummaries {
    private GlobalReconciliationSummaries() {}

    /** Starts a global reconciliation summary in status draft. */
    public static GlobalReconciliationSummary newGlobalReconciliationSummary(String code, String title) {
        return new GlobalReconciliationSummary(
                code,
                title,
                "",
                0.0,
                "",
                "",
                0.0,
                GlobalReconciliationSummaryStatus.DRAFT);
    }
}
