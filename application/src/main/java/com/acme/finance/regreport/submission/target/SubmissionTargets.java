package com.acme.finance.regreport.submission.target;

public final class SubmissionTargets {
    private SubmissionTargets() {}

    /** Starts a submission target in status draft. */
    public static SubmissionTarget newSubmissionTarget(String code, String label) {
        return new SubmissionTarget(code, label, "", 0, 0, SubmissionTargetStatus.DRAFT);
    }
}
