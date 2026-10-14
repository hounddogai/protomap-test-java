package com.acme.finance.closeops.reconciliation.threshold;

public final class ScheduledReconciliationCycles {
    private ScheduledReconciliationCycles() {}

    /** Starts a scheduled reconciliation cycle in status proposed. */
    public static ScheduledReconciliationCycle newScheduledReconciliationCycle(String code, String title) {
        return new ScheduledReconciliationCycle(
                code,
                title,
                0,
                0,
                0.0,
                "",
                0.0,
                ScheduledReconciliationCycleStatus.PROPOSED);
    }
}
