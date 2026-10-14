package com.acme.finance.investor.nav.recorditem;

public final class ManualNavRecords {
    private ManualNavRecords() {}

    /** Starts a manual nav record in status created. */
    public static ManualNavRecord newManualNavRecord(String code, String name) {
        return new ManualNavRecord(code, name, "", 0, "", ManualNavRecordStatus.CREATED);
    }
}
