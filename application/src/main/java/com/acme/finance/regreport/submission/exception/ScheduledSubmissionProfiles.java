package com.acme.finance.regreport.submission.exception;

public final class ScheduledSubmissionProfiles {
    private ScheduledSubmissionProfiles() {}

    /** Starts a scheduled submission profile in status planned. */
    public static ScheduledSubmissionProfile newScheduledSubmissionProfile(String code, String label) {
        return new ScheduledSubmissionProfile(code, label, false, 0, "", ScheduledSubmissionProfileStatus.PLANNED);
    }
}
