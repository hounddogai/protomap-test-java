package com.acme.finance.closeops.reconciliation.reservation;

public final class ReconciliationAllocations {
    private ReconciliationAllocations() {}

    /** Starts a reconciliation allocation in status proposed. */
    public static ReconciliationAllocation newReconciliationAllocation(String code, String name) {
        return new ReconciliationAllocation(code, name, 0, "", 0, ReconciliationAllocationStatus.PROPOSED);
    }
}
