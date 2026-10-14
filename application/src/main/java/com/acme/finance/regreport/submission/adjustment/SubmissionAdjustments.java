package com.acme.finance.regreport.submission.adjustment;

public final class SubmissionAdjustments {
    private SubmissionAdjustments() {}

    /** Starts a submission adjustment in status proposed. */
    public static SubmissionAdjustment newSubmissionAdjustment(String code, String label) {
        return new SubmissionAdjustment(
                code,
                label,
                "",
                "",
                0,
                "",
                false,
                0.0,
                "",
                "",
                SubmissionAdjustmentStatus.PROPOSED);
    }
}
