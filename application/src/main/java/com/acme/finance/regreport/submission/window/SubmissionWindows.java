package com.acme.finance.regreport.submission.window;

public final class SubmissionWindows {
    private SubmissionWindows() {}

    /** Starts a submission window in status draft. */
    public static SubmissionWindow newSubmissionWindow(String code, String name) {
        return new SubmissionWindow(code, name, "", "", 0.0, 0.0, 0.0, 0, SubmissionWindowStatus.DRAFT);
    }
}
