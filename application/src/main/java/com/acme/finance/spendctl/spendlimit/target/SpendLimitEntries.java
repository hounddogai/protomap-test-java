package com.acme.finance.spendctl.spendlimit.target;

public final class SpendLimitEntries {
    private SpendLimitEntries() {}

    /** Starts a spend limit entry in status draft. */
    public static SpendLimitEntry newSpendLimitEntry(String code, String label) {
        return new SpendLimitEntry(code, label, "", "", "", 0.0, 0.0, "", 0.0, 0, SpendLimitEntryStatus.DRAFT);
    }
}
