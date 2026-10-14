package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;

public final class ReconciliationDigests {
    private ReconciliationDigests() {}

    /** Starts a reconciliation digest in status draft. */
    public static ReconciliationDigest newReconciliationDigest(String code, String label) {
        return new ReconciliationDigest(
                code,
                label,
                "",
                0.0,
                new ArrayList<>(),
                0,
                0,
                0,
                "",
                ReconciliationDigestStatus.DRAFT);
    }
}
