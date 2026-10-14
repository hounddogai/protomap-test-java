package com.acme.finance.regreport.submission.draft;

public final class ManualSubmissionRecords {
    private ManualSubmissionRecords() {}

    /** Starts a manual submission record in status requested. */
    public static ManualSubmissionRecord newManualSubmissionRecord(String code, String name) {
        return new ManualSubmissionRecord(
                code,
                name,
                0,
                0.0,
                0,
                0,
                0,
                false,
                "",
                ManualSubmissionRecordStatus.REQUESTED);
    }
}
