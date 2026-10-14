package com.acme.finance.taxops.taxreturn.score;

public final class TaxReturnSnapshots {
    private TaxReturnSnapshots() {}

    /** Starts a tax return snapshot in status requested. */
    public static TaxReturnSnapshot newTaxReturnSnapshot(String code, String name) {
        return new TaxReturnSnapshot(code, name, 0.0, 0.0, "", 0, 0, TaxReturnSnapshotStatus.REQUESTED);
    }
}
