package com.acme.finance.regreport.filing.metric;

public final class ScheduledFilingLedgers {
    private ScheduledFilingLedgers() {}

    /** Starts a scheduled filing ledger in status proposed. */
    public static ScheduledFilingLedger newScheduledFilingLedger(String code, String title) {
        return new ScheduledFilingLedger(
                code,
                title,
                "",
                0,
                0,
                "",
                false,
                0.0,
                0.0,
                ScheduledFilingLedgerStatus.PROPOSED);
    }
}
