package com.acme.finance.closeops.reconciliation.budget;

public final class ReconciliationNotices {
    private ReconciliationNotices() {}

    /** Starts a reconciliation notice in status requested. */
    public static ReconciliationNotice newReconciliationNotice(String code, String title) {
        return new ReconciliationNotice(
                code,
                title,
                0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                0,
                "",
                ReconciliationNoticeStatus.REQUESTED);
    }
}
