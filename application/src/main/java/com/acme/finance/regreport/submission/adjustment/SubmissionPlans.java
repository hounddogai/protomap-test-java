package com.acme.finance.regreport.submission.adjustment;

public final class SubmissionPlans {
    private SubmissionPlans() {}

    /** Starts a submission plan in status draft. */
    public static SubmissionPlan newSubmissionPlan(String code, String label) {
        return new SubmissionPlan(code, label, 0.0, 0, "", 0.0, "", false, SubmissionPlanStatus.DRAFT);
    }
}
