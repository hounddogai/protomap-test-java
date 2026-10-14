package com.acme.finance.regreport.submission.metric;

public final class SubmissionAgreements {
    private SubmissionAgreements() {}

    /** Starts a submission agreement in status new. */
    public static SubmissionAgreement newSubmissionAgreement(String code, String title) {
        return new SubmissionAgreement(code, title, 0.0, "", "", SubmissionAgreementStatus.NEW);
    }
}
