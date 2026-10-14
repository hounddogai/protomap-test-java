package com.acme.finance.regreport.submission.profile;

public final class SubmissionProfiles {
    private SubmissionProfiles() {}

    /** Starts a submission profile in status requested. */
    public static SubmissionProfile newSubmissionProfile(String code, String title) {
        return new SubmissionProfile(code, title, "", 0, "", 0, "", 0.0, 0.0, "", SubmissionProfileStatus.REQUESTED);
    }
}
