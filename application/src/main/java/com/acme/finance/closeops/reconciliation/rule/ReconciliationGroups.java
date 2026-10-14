package com.acme.finance.closeops.reconciliation.rule;

public final class ReconciliationGroups {
    private ReconciliationGroups() {}

    /** Starts a reconciliation group in status idle. */
    public static ReconciliationGroup newReconciliationGroup(String code, String label) {
        return new ReconciliationGroup(code, label, 0, 0, 0, false, "", "", ReconciliationGroupStatus.IDLE);
    }
}
