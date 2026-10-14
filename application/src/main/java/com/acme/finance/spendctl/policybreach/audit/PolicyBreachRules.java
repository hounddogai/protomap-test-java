package com.acme.finance.spendctl.policybreach.audit;

public final class PolicyBreachRules {
    private PolicyBreachRules() {}

    /** Starts a policy breach rule in status planned. */
    public static PolicyBreachRule newPolicyBreachRule(String code, String name) {
        return new PolicyBreachRule(code, name, 0.0, 0.0, "", "", 0.0, PolicyBreachRuleStatus.PLANNED);
    }
}
