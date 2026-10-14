package com.acme.finance.revrec.billing.notice;

public final class BillingEntries {
    private BillingEntries() {}

    /** Starts a billing entry in status idle. */
    public static BillingEntry newBillingEntry(String code, String label) {
        return new BillingEntry(code, label, 0.0, 0, "", "", BillingEntryStatus.IDLE);
    }
}
