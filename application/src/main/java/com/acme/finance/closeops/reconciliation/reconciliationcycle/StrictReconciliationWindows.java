package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public final class StrictReconciliationWindows {
    private StrictReconciliationWindows() {}

    /** Starts a strict reconciliation window in status idle. */
    public static StrictReconciliationWindow newStrictReconciliationWindow(String code, String title) {
        return new StrictReconciliationWindow(
                code,
                title,
                false,
                "",
                0.0,
                0,
                0.0,
                "",
                0.0,
                0,
                StrictReconciliationWindowStatus.IDLE);
    }
}
