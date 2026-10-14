package com.acme.finance.closeops.reconciliation.threshold;

public final class ReconciliationSlots {
    private ReconciliationSlots() {}

    /** Starts a reconciliation slot in status proposed. */
    public static ReconciliationSlot newReconciliationSlot(String code, String title) {
        return new ReconciliationSlot(code, title, 0, 0, "", 0.0, 0, ReconciliationSlotStatus.PROPOSED);
    }
}
