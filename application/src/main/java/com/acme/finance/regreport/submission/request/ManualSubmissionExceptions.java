package com.acme.finance.regreport.submission.request;

public final class ManualSubmissionExceptions {
    private ManualSubmissionExceptions() {}

    /** Starts a manual submission exception in status new. */
    public static ManualSubmissionException newManualSubmissionException(String code, String title) {
        return new ManualSubmissionException(code, title, "", 0.0, 0.0, ManualSubmissionExceptionStatus.NEW);
    }
}
