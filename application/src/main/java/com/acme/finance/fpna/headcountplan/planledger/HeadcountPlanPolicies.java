package com.acme.finance.fpna.headcountplan.planledger;

public final class HeadcountPlanPolicies {
    private HeadcountPlanPolicies() {}

    /** Starts a headcount plan policy in status proposed. */
    public static HeadcountPlanPolicy newHeadcountPlanPolicy(String code, String title) {
        return new HeadcountPlanPolicy(code, title, "", 0.0, false, 0.0, 0.0, HeadcountPlanPolicyStatus.PROPOSED);
    }
}
