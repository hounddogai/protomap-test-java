package com.acme.finance.regreport.statutoryreturn.returnestimate;

public final class StatutoryReturnRecords {
    private StatutoryReturnRecords() {}

    /** Starts a statutory return record in status open. */
    public static StatutoryReturnRecord newStatutoryReturnRecord(String code, String name) {
        return new StatutoryReturnRecord(code, name, "", "", "", false, "", 0, "", StatutoryReturnRecordStatus.OPEN);
    }
}
