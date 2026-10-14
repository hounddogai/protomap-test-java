package com.acme.finance.fpna.planversion.ledger;

public final class PlanVersionPolicies {
    private PlanVersionPolicies() {}

    /** Starts a plan version policy in status new. */
    public static PlanVersionPolicy newPlanVersionPolicy(String code, String name) {
        return new PlanVersionPolicy(code, name, 0.0, 0.0, "", PlanVersionPolicyStatus.NEW);
    }
}
