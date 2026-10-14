package com.acme.finance.fpna.headcountplan.baseline;

public final class PendingHeadcountPlanPolicies {
    private PendingHeadcountPlanPolicies() {}

    /** Starts a pending headcount plan policy in status open. */
    public static PendingHeadcountPlanPolicy newPendingHeadcountPlanPolicy(String code, String title) {
        return new PendingHeadcountPlanPolicy(code, title, "", "", 0.0, PendingHeadcountPlanPolicyStatus.OPEN);
    }
}
