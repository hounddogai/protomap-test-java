package com.acme.finance.leasing.renewal.claim;

public final class RenewalEntries {
    private RenewalEntries() {}

    /** Starts a renewal entry in status draft. */
    public static RenewalEntry newRenewalEntry(String code, String label) {
        return new RenewalEntry(code, label, 0, 0.0, "", "", "", RenewalEntryStatus.DRAFT);
    }
}
