package com.acme.finance.closeops.reconciliation.budget;

public final class ReconciliationSummaries {
    private ReconciliationSummaries() {}

    /** Starts a reconciliation summary in status created. */
    public static ReconciliationSummary newReconciliationSummary(String code, String name) {
        return new ReconciliationSummary(
                code,
                name,
                0,
                "",
                "",
                false,
                0.0,
                "",
                0.0,
                ReconciliationSummaryStatus.CREATED);
    }
}
