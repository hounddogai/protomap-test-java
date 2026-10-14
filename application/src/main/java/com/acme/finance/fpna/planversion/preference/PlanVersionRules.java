package com.acme.finance.fpna.planversion.preference;

public final class PlanVersionRules {
    private PlanVersionRules() {}

    /** Starts a plan version rule in status requested. */
    public static PlanVersionRule newPlanVersionRule(String code, String label) {
        return new PlanVersionRule(code, label, "", "", "", 0.0, "", 0.0, PlanVersionRuleStatus.REQUESTED);
    }
}
