package com.acme.finance.regreport.submission.submissionadjustment;

public final class SubmissionQuotas {
    private SubmissionQuotas() {}

    /** Starts a submission quota in status draft. */
    public static SubmissionQuota newSubmissionQuota(String code, String label) {
        return new SubmissionQuota(code, label, 0, 0.0, false, 0, 0.0, 0, 0, SubmissionQuotaStatus.DRAFT);
    }
}
