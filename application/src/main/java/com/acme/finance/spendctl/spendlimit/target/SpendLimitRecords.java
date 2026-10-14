package com.acme.finance.spendctl.spendlimit.target;

public final class SpendLimitRecords {
    private SpendLimitRecords() {}

    /** Starts a spend limit record in status open. */
    public static SpendLimitRecord newSpendLimitRecord(String code, String title) {
        return new SpendLimitRecord(code, title, "", false, "", 0.0, SpendLimitRecordStatus.OPEN);
    }
}
