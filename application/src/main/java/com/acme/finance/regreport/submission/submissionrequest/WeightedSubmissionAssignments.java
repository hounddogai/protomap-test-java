package com.acme.finance.regreport.submission.submissionrequest;

public final class WeightedSubmissionAssignments {
    private WeightedSubmissionAssignments() {}

    /** Starts a weighted submission assignment in status draft. */
    public static WeightedSubmissionAssignment newWeightedSubmissionAssignment(String code, String name) {
        return new WeightedSubmissionAssignment(
                code,
                name,
                "",
                "",
                0,
                0.0,
                0.0,
                false,
                WeightedSubmissionAssignmentStatus.DRAFT);
    }
}
