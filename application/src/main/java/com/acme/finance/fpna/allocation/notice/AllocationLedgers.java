package com.acme.finance.fpna.allocation.notice;

public final class AllocationLedgers {
    private AllocationLedgers() {}

    /** Starts a allocation ledger in status idle. */
    public static AllocationLedger newAllocationLedger(String code, String title) {
        return new AllocationLedger(code, title, "", 0, 0, 0.0, 0.0, "", AllocationLedgerStatus.IDLE);
    }
}
