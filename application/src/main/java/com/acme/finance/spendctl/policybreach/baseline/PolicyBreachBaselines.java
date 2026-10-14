package com.acme.finance.spendctl.policybreach.baseline;

public final class PolicyBreachBaselines {
    private PolicyBreachBaselines() {}

    /** Starts a policy breach baseline in status open. */
    public static PolicyBreachBaseline newPolicyBreachBaseline(String code, String name) {
        return new PolicyBreachBaseline(
                code,
                name,
                false,
                0.0,
                0,
                "",
                0.0,
                0.0,
                0,
                "",
                PolicyBreachBaselineStatus.OPEN);
    }
}
