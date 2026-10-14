package com.acme.finance.fpna.driver.driverrule;

public final class DriverDigests {
    private DriverDigests() {}

    /** Starts a driver digest in status idle. */
    public static DriverDigest newDriverDigest(String code, String label) {
        return new DriverDigest(code, label, "", "", 0.0, DriverDigestStatus.IDLE);
    }
}
