package com.acme.finance.fpna.driver.variance;

public final class DriverSnapshots {
    private DriverSnapshots() {}

    /** Starts a driver snapshot in status new. */
    public static DriverSnapshot newDriverSnapshot(String code, String label) {
        return new DriverSnapshot(code, label, "", 0.0, 0.0, "", false, "", "", DriverSnapshotStatus.NEW);
    }
}
