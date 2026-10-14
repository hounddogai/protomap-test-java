package com.acme.finance.spendctl.policybreach.audit;

public final class PolicyBreachOverrides {
    private PolicyBreachOverrides() {}

    /** Starts a policy breach override in status planned. */
    public static PolicyBreachOverride newPolicyBreachOverride(String code, String title) {
        return new PolicyBreachOverride(
                code,
                title,
                "",
                0.0,
                0,
                0.0,
                0.0,
                "",
                0,
                0,
                PolicyBreachOverrideStatus.PLANNED);
    }
}
