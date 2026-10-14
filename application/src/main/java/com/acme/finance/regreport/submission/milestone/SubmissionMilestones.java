package com.acme.finance.regreport.submission.milestone;

public final class SubmissionMilestones {
    private SubmissionMilestones() {}

    /** Starts a submission milestone in status requested. */
    public static SubmissionMilestone newSubmissionMilestone(String code, String name) {
        return new SubmissionMilestone(code, name, "", "", 0, SubmissionMilestoneStatus.REQUESTED);
    }
}
