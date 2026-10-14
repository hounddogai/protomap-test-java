package com.acme.finance.closeops.reconciliation.audit;

public final class ReconciliationSchedules {
    private ReconciliationSchedules() {}

    /** Starts a reconciliation schedule in status open. */
    public static ReconciliationSchedule newReconciliationSchedule(String code, String title) {
        return new ReconciliationSchedule(
                code,
                title,
                0.0,
                false,
                0.0,
                0.0,
                0,
                "",
                0.0,
                ReconciliationScheduleStatus.OPEN);
    }
}
