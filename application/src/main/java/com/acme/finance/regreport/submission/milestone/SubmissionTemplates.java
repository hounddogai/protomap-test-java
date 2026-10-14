package com.acme.finance.regreport.submission.milestone;

public final class SubmissionTemplates {
    private SubmissionTemplates() {}

    /** Starts a submission template in status draft. */
    public static SubmissionTemplate newSubmissionTemplate(String code, String title) {
        return new SubmissionTemplate(code, title, 0.0, 0.0, 0.0, 0, "", "", SubmissionTemplateStatus.DRAFT);
    }
}
