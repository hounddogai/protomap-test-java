package com.acme.finance.fpna.driver.agreement;

public final class DriverPreferences {
    private DriverPreferences() {}

    /** Starts a driver preference in status requested. */
    public static DriverPreference newDriverPreference(String code, String label) {
        return new DriverPreference(code, label, 0, "", 0.0, 0.0, 0.0, 0, 0.0, 0, 0, DriverPreferenceStatus.REQUESTED);
    }
}
