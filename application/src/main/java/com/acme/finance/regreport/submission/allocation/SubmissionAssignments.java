package com.acme.finance.regreport.submission.allocation;

import java.util.HashMap;

public final class SubmissionAssignments {
    private SubmissionAssignments() {}

    /** Starts a submission assignment in status idle. */
    public static SubmissionAssignment newSubmissionAssignment(String code, String name) {
        return new SubmissionAssignment(
                code,
                name,
                false,
                0,
                false,
                0.0,
                new HashMap<>(),
                SubmissionAssignmentStatus.IDLE);
    }
}
