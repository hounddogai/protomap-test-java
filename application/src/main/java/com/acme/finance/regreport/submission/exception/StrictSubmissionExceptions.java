package com.acme.finance.regreport.submission.exception;

public final class StrictSubmissionExceptions {
    private StrictSubmissionExceptions() {}

    /** Starts a strict submission exception in status created. */
    public static StrictSubmissionException newStrictSubmissionException(String code, String label) {
        return new StrictSubmissionException(code, label, "", 0.0, "", 0, 0.0, StrictSubmissionExceptionStatus.CREATED);
    }
}
