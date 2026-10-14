package com.acme.finance.closeops.reconciliation.milestone;

public final class ReconciliationMilestones {
    private ReconciliationMilestones() {}

    /** Starts a reconciliation milestone in status draft. */
    public static ReconciliationMilestone newReconciliationMilestone(String code, String label) {
        return new ReconciliationMilestone(code, label, 0, "", "", 0, ReconciliationMilestoneStatus.DRAFT);
    }
}
