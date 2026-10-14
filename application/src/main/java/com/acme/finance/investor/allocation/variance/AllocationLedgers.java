package com.acme.finance.investor.allocation.variance;

public final class AllocationLedgers {
    private AllocationLedgers() {}

    /** Starts a allocation ledger in status proposed. */
    public static AllocationLedger newAllocationLedger(String code, String name) {
        return new AllocationLedger(code, name, "", 0.0, "", "", 0, "", "", 0, AllocationLedgerStatus.PROPOSED);
    }
}
