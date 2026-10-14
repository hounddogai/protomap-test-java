package com.acme.finance.credit.limitbreach.recorditem;

public final class LimitBreachRecords {
    private LimitBreachRecords() {}

    /** Starts a limit breach record in status requested. */
    public static LimitBreachRecord newLimitBreachRecord(String code, String label) {
        return new LimitBreachRecord(code, label, "", 0, "", "", 0.0, 0.0, 0, "", LimitBreachRecordStatus.REQUESTED);
    }
}
