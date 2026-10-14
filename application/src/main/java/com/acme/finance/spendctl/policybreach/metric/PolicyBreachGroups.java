package com.acme.finance.spendctl.policybreach.metric;

public final class PolicyBreachGroups {
    private PolicyBreachGroups() {}

    /** Starts a policy breach group in status idle. */
    public static PolicyBreachGroup newPolicyBreachGroup(String code, String title) {
        return new PolicyBreachGroup(code, title, 0.0, "", 0.0, "", 0, 0, 0, "", "", PolicyBreachGroupStatus.IDLE);
    }
}
