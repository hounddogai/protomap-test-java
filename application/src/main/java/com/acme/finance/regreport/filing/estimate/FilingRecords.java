package com.acme.finance.regreport.filing.estimate;

public final class FilingRecords {
    private FilingRecords() {}

    /** Starts a filing record in status new. */
    public static FilingRecord newFilingRecord(String code, String title) {
        return new FilingRecord(code, title, 0.0, "", "", 0, 0.0, 0, FilingRecordStatus.NEW);
    }
}
