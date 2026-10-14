package com.acme.finance.closeops.reconciliation.group;

public final class ReconciliationManifests {
    private ReconciliationManifests() {}

    /** Starts a reconciliation manifest in status draft. */
    public static ReconciliationManifest newReconciliationManifest(String code, String title) {
        return new ReconciliationManifest(code, title, "", 0.0, 0, "", ReconciliationManifestStatus.DRAFT);
    }
}
