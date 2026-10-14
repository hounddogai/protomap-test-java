package com.acme.finance.fpna.driver.milestone;

public final class GlobalDriverRecords {
    private GlobalDriverRecords() {}

    /** Starts a global driver record in status created. */
    public static GlobalDriverRecord newGlobalDriverRecord(String code, String label) {
        return new GlobalDriverRecord(code, label, "", 0.0, "", "", 0.0, 0.0, "", 0, GlobalDriverRecordStatus.CREATED);
    }
}
