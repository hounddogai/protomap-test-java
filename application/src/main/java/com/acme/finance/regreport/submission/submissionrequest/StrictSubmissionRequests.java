package com.acme.finance.regreport.submission.submissionrequest;

public final class StrictSubmissionRequests {
    private StrictSubmissionRequests() {}

    /** Starts a strict submission request in status open. */
    public static StrictSubmissionRequest newStrictSubmissionRequest(String code, String name) {
        return new StrictSubmissionRequest(code, name, 0, 0, "", 0, 0, 0.0, false, StrictSubmissionRequestStatus.OPEN);
    }
}
