package com.acme.finance.regreport.submission.submissionadjustment;

public final class SubmissionDrafts {
    private SubmissionDrafts() {}

    /** Starts a submission draft in status idle. */
    public static SubmissionDraft newSubmissionDraft(String code, String title) {
        return new SubmissionDraft(code, title, 0.0, 0.0, "", 0.0, SubmissionDraftStatus.IDLE);
    }
}
