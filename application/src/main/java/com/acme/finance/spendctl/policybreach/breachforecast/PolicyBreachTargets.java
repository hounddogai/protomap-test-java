package com.acme.finance.spendctl.policybreach.breachforecast;

public final class PolicyBreachTargets {
    private PolicyBreachTargets() {}

    /** Starts a policy breach target in status proposed. */
    public static PolicyBreachTarget newPolicyBreachTarget(String code, String name) {
        return new PolicyBreachTarget(code, name, "", false, "", "", 0, "", 0.0, PolicyBreachTargetStatus.PROPOSED);
    }
}
