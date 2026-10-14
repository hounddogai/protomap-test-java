package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;

public final class ReconciliationOverrides {
    private ReconciliationOverrides() {}

    /** Starts a reconciliation override in status proposed. */
    public static ReconciliationOverride newReconciliationOverride(String code, String label) {
        return new ReconciliationOverride(
                code,
                label,
                0,
                0,
                "",
                "",
                "",
                new ArrayList<>(),
                "",
                "",
                ReconciliationOverrideStatus.PROPOSED);
    }
}
