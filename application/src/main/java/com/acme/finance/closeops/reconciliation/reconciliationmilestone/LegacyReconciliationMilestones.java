package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public final class LegacyReconciliationMilestones {
    private LegacyReconciliationMilestones() {}

    /** Starts a legacy reconciliation milestone in status requested. */
    public static LegacyReconciliationMilestone newLegacyReconciliationMilestone(String code, String title) {
        return new LegacyReconciliationMilestone(
                code,
                title,
                0.0,
                "",
                0,
                0,
                0,
                0.0,
                0,
                "",
                LegacyReconciliationMilestoneStatus.REQUESTED);
    }
}
