package com.acme.finance.closeops.reconciliation.reconciliationgroup;

public final class TieredReconciliationLedgers {
    private TieredReconciliationLedgers() {}

    /** Starts a tiered reconciliation ledger in status new. */
    public static TieredReconciliationLedger newTieredReconciliationLedger(String code, String name) {
        return new TieredReconciliationLedger(code, name, "", "", 0, "", "", 0, TieredReconciliationLedgerStatus.NEW);
    }
}
