package com.acme.finance.spendctl.policybreach.overrideitem;

public final class PrimaryPolicyBreachOverrides {
    private PrimaryPolicyBreachOverrides() {}

    /** Starts a primary policy breach override in status idle. */
    public static PrimaryPolicyBreachOverride newPrimaryPolicyBreachOverride(String code, String title) {
        return new PrimaryPolicyBreachOverride(
                code,
                title,
                0.0,
                false,
                0.0,
                0,
                0,
                "",
                "",
                0.0,
                0.0,
                PrimaryPolicyBreachOverrideStatus.IDLE);
    }
}
