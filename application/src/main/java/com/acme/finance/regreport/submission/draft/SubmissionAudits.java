package com.acme.finance.regreport.submission.draft;

public final class SubmissionAudits {
    private SubmissionAudits() {}

    /** Starts a submission audit in status new. */
    public static SubmissionAudit newSubmissionAudit(String code, String label) {
        return new SubmissionAudit(code, label, "", 0.0, 0.0, SubmissionAuditStatus.NEW);
    }
}
