package com.acme.finance.closeops.reconciliation.reconciliationgroup;

public final class ScheduledReconciliationGroups {
    private ScheduledReconciliationGroups() {}

    /** Starts a scheduled reconciliation group in status new. */
    public static ScheduledReconciliationGroup newScheduledReconciliationGroup(String code, String title) {
        return new ScheduledReconciliationGroup(
                code,
                title,
                0,
                0.0,
                0,
                "",
                0.0,
                0,
                0,
                0,
                "",
                ScheduledReconciliationGroupStatus.NEW);
    }
}
