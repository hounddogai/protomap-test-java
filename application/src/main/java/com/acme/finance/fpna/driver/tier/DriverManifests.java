package com.acme.finance.fpna.driver.tier;

public final class DriverManifests {
    private DriverManifests() {}

    /** Starts a driver manifest in status draft. */
    public static DriverManifest newDriverManifest(String code, String name) {
        return new DriverManifest(code, name, 0, "", 0.0, "", false, DriverManifestStatus.DRAFT);
    }
}
