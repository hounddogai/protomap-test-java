package com.acme.finance.spendctl.policybreach.breachwindow;

public final class ManualPolicyBreachRules {
    private ManualPolicyBreachRules() {}

    /** Starts a manual policy breach rule in status idle. */
    public static ManualPolicyBreachRule newManualPolicyBreachRule(String code, String title) {
        return new ManualPolicyBreachRule(code, title, 0.0, 0, 0.0, 0, 0, 0.0, ManualPolicyBreachRuleStatus.IDLE);
    }
}
