package com.acme.finance.spendctl.policybreach.draft;

public final class ScheduledPolicyBreachRules {
    private ScheduledPolicyBreachRules() {}

    /** Starts a scheduled policy breach rule in status planned. */
    public static ScheduledPolicyBreachRule newScheduledPolicyBreachRule(String code, String label) {
        return new ScheduledPolicyBreachRule(code, label, "", 0, 0.0, 0, "", ScheduledPolicyBreachRuleStatus.PLANNED);
    }
}
