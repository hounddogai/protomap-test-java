package com.acme.finance.spendctl.policybreach.adjustment;

public final class ManualPolicyBreachAdjustments {
    private ManualPolicyBreachAdjustments() {}

    /** Starts a manual policy breach adjustment in status created. */
    public static ManualPolicyBreachAdjustment newManualPolicyBreachAdjustment(String code, String label) {
        return new ManualPolicyBreachAdjustment(
                code,
                label,
                0.0,
                "",
                "",
                "",
                ManualPolicyBreachAdjustmentStatus.CREATED);
    }
}
