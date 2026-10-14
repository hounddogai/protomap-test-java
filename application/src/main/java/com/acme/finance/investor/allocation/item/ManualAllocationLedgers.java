package com.acme.finance.investor.allocation.item;

public final class ManualAllocationLedgers {
    private ManualAllocationLedgers() {}

    /** Starts a manual allocation ledger in status proposed. */
    public static ManualAllocationLedger newManualAllocationLedger(String code, String title) {
        return new ManualAllocationLedger(code, title, 0.0, "", 0, "", false, ManualAllocationLedgerStatus.PROPOSED);
    }
}
