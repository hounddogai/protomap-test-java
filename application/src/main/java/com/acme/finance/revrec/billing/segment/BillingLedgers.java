package com.acme.finance.revrec.billing.segment;

public final class BillingLedgers {
    private BillingLedgers() {}

    /** Starts a billing ledger in status open. */
    public static BillingLedger newBillingLedger(String code, String label) {
        return new BillingLedger(code, label, 0.0, false, 0, 0.0, "", BillingLedgerStatus.OPEN);
    }
}
