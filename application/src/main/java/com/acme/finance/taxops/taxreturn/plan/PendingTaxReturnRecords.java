package com.acme.finance.taxops.taxreturn.plan;

public final class PendingTaxReturnRecords {
    private PendingTaxReturnRecords() {}

    /** Starts a pending tax return record in status idle. */
    public static PendingTaxReturnRecord newPendingTaxReturnRecord(String code, String title) {
        return new PendingTaxReturnRecord(code, title, "", 0, 0.0, PendingTaxReturnRecordStatus.IDLE);
    }
}
