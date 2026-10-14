package com.acme.finance.spendctl.policybreach.draft;

public final class ManualPolicyBreachOverrides {
    private ManualPolicyBreachOverrides() {}

    /** Starts a manual policy breach override in status created. */
    public static ManualPolicyBreachOverride newManualPolicyBreachOverride(String code, String label) {
        return new ManualPolicyBreachOverride(
                code,
                label,
                0,
                0.0,
                0,
                "",
                "",
                "",
                ManualPolicyBreachOverrideStatus.CREATED);
    }
}
