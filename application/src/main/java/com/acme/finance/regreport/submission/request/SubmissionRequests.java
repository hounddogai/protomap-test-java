package com.acme.finance.regreport.submission.request;

public final class SubmissionRequests {
    private SubmissionRequests() {}

    /** Starts a submission request in status open. */
    public static SubmissionRequest newSubmissionRequest(String code, String title) {
        return new SubmissionRequest(code, title, "", 0, 0.0, 0, 0, "", 0.0, SubmissionRequestStatus.OPEN);
    }
}
