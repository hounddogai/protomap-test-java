package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;

public final class ReconciliationWindows {
    private ReconciliationWindows() {}

    /** Starts a reconciliation window in status draft. */
    public static ReconciliationWindow newReconciliationWindow(String code, String label) {
        return new ReconciliationWindow(code, label, 0.0, 0.0, "", new ArrayList<>(), ReconciliationWindowStatus.DRAFT);
    }
}
