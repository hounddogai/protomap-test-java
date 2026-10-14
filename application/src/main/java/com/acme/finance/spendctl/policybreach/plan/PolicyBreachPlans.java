package com.acme.finance.spendctl.policybreach.plan;

public final class PolicyBreachPlans {
    private PolicyBreachPlans() {}

    /** Starts a policy breach plan in status open. */
    public static PolicyBreachPlan newPolicyBreachPlan(String code, String name) {
        return new PolicyBreachPlan(code, name, 0.0, 0, 0.0, 0, "", 0.0, "", "", 0, PolicyBreachPlanStatus.OPEN);
    }
}
