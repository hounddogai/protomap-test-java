package com.acme.finance.spendctl.spendlimit.milestone;

public final class GlobalSpendLimitRecords {
    private GlobalSpendLimitRecords() {}

    /** Starts a global spend limit record in status proposed. */
    public static GlobalSpendLimitRecord newGlobalSpendLimitRecord(String code, String label) {
        return new GlobalSpendLimitRecord(code, label, 0.0, "", 0.0, GlobalSpendLimitRecordStatus.PROPOSED);
    }
}
