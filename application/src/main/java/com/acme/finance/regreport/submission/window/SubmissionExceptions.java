package com.acme.finance.regreport.submission.window;

public final class SubmissionExceptions {
    private SubmissionExceptions() {}

    /** Starts a submission exception in status requested. */
    public static SubmissionException newSubmissionException(String code, String title) {
        return new SubmissionException(code, title, "", 0, 0.0, SubmissionExceptionStatus.REQUESTED);
    }
}
