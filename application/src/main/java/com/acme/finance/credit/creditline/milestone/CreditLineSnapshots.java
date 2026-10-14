package com.acme.finance.credit.creditline.milestone;

public final class CreditLineSnapshots {
    private CreditLineSnapshots() {}

    /** Starts a credit line snapshot in status requested. */
    public static CreditLineSnapshot newCreditLineSnapshot(String code, String name) {
        return new CreditLineSnapshot(code, name, "", 0.0, 0, 0.0, CreditLineSnapshotStatus.REQUESTED);
    }
}
