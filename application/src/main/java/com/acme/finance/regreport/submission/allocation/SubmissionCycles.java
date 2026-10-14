package com.acme.finance.regreport.submission.allocation;

public final class SubmissionCycles {
    private SubmissionCycles() {}

    /** Starts a submission cycle in status planned. */
    public static SubmissionCycle newSubmissionCycle(String code, String title) {
        return new SubmissionCycle(code, title, 0.0, 0.0, 0, "", false, 0.0, 0, 0, 0, SubmissionCycleStatus.PLANNED);
    }
}
