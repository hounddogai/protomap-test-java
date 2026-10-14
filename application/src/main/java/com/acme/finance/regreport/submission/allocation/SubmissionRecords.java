package com.acme.finance.regreport.submission.allocation;

public final class SubmissionRecords {
    private SubmissionRecords() {}

    /** Starts a submission record in status planned. */
    public static SubmissionRecord newSubmissionRecord(String code, String label) {
        return new SubmissionRecord(code, label, false, 0, "", "", "", SubmissionRecordStatus.PLANNED);
    }
}
