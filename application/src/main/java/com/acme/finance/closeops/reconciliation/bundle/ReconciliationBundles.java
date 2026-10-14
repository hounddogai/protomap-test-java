package com.acme.finance.closeops.reconciliation.bundle;

public final class ReconciliationBundles {
    private ReconciliationBundles() {}

    /** Starts a reconciliation bundle in status created. */
    public static ReconciliationBundle newReconciliationBundle(String code, String name) {
        return new ReconciliationBundle(code, name, 0.0, 0, 0.0, ReconciliationBundleStatus.CREATED);
    }
}
