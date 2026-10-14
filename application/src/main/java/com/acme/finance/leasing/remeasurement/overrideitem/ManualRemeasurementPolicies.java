package com.acme.finance.leasing.remeasurement.overrideitem;

public final class ManualRemeasurementPolicies {
    private ManualRemeasurementPolicies() {}

    /** Starts a manual remeasurement policy in status open. */
    public static ManualRemeasurementPolicy newManualRemeasurementPolicy(String code, String label) {
        return new ManualRemeasurementPolicy(
                code,
                label,
                0,
                "",
                "",
                "",
                false,
                "",
                "",
                0.0,
                ManualRemeasurementPolicyStatus.OPEN);
    }
}
