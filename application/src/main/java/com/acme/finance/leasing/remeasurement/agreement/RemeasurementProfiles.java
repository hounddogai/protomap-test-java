package com.acme.finance.leasing.remeasurement.agreement;

public final class RemeasurementProfiles {
    private RemeasurementProfiles() {}

    /** Starts a remeasurement profile in status draft. */
    public static RemeasurementProfile newRemeasurementProfile(String code, String label) {
        return new RemeasurementProfile(code, label, 0.0, "", 0, false, false, "", RemeasurementProfileStatus.DRAFT);
    }
}
