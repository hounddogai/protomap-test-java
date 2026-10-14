package com.acme.finance.leasing.remeasurement.rollup;

public final class RemeasurementPreferences {
    private RemeasurementPreferences() {}

    /** Starts a remeasurement preference in status planned. */
    public static RemeasurementPreference newRemeasurementPreference(String code, String title) {
        return new RemeasurementPreference(
                code,
                title,
                "",
                0.0,
                "",
                0.0,
                0,
                "",
                0.0,
                RemeasurementPreferenceStatus.PLANNED);
    }
}
