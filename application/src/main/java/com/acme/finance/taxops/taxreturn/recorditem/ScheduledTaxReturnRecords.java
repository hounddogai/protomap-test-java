package com.acme.finance.taxops.taxreturn.recorditem;

public final class ScheduledTaxReturnRecords {
    private ScheduledTaxReturnRecords() {}

    /** Starts a scheduled tax return record in status idle. */
    public static ScheduledTaxReturnRecord newScheduledTaxReturnRecord(String code, String title) {
        return new ScheduledTaxReturnRecord(code, title, 0, 0, 0, 0.0, 0.0, 0, "", ScheduledTaxReturnRecordStatus.IDLE);
    }
}
