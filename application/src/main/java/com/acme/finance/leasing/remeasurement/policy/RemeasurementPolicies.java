package com.acme.finance.leasing.remeasurement.policy;

public final class RemeasurementPolicies {
    private RemeasurementPolicies() {}

    /** Starts a remeasurement policy in status draft. */
    public static RemeasurementPolicy newRemeasurementPolicy(String code, String title) {
        return new RemeasurementPolicy(code, title, 0, 0.0, false, 0, 0.0, RemeasurementPolicyStatus.DRAFT);
    }
}
