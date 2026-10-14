package com.acme.finance.regreport.submission.submissionrequest;

public final class SubmissionPreferences {
    private SubmissionPreferences() {}

    /** Starts a submission preference in status created. */
    public static SubmissionPreference newSubmissionPreference(String code, String name) {
        return new SubmissionPreference(code, name, "", "", "", "", 0.0, SubmissionPreferenceStatus.CREATED);
    }
}
