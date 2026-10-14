package com.acme.finance.regreport.submission.reservation;

public final class SubmissionGroups {
    private SubmissionGroups() {}

    /** Starts a submission group in status created. */
    public static SubmissionGroup newSubmissionGroup(String code, String name) {
        return new SubmissionGroup(code, name, "", 0.0, "", "", SubmissionGroupStatus.CREATED);
    }
}
