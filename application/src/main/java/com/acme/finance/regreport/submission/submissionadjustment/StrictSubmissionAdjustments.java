package com.acme.finance.regreport.submission.submissionadjustment;

public final class StrictSubmissionAdjustments {
    private StrictSubmissionAdjustments() {}

    /** Starts a strict submission adjustment in status created. */
    public static StrictSubmissionAdjustment newStrictSubmissionAdjustment(String code, String label) {
        return new StrictSubmissionAdjustment(
                code,
                label,
                0,
                "",
                0,
                0.0,
                0,
                0,
                0,
                "",
                StrictSubmissionAdjustmentStatus.CREATED);
    }
}
