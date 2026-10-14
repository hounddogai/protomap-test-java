package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;

public final class FilingRecords {
    private FilingRecords() {}

    /** Starts a filing record in status new. */
    public static FilingRecord newFilingRecord(String code, String label) {
        return new FilingRecord(
                code,
                label,
                0,
                0,
                0.0,
                "",
                0.0,
                new ArrayList<>(),
                0.0,
                0.0,
                0.0,
                FilingRecordStatus.NEW);
    }
}
