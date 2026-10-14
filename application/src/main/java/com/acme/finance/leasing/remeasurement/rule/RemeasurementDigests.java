package com.acme.finance.leasing.remeasurement.rule;

public final class RemeasurementDigests {
    private RemeasurementDigests() {}

    /** Starts a remeasurement digest in status idle. */
    public static RemeasurementDigest newRemeasurementDigest(String code, String label) {
        return new RemeasurementDigest(code, label, "", "", 0, 0, RemeasurementDigestStatus.IDLE);
    }
}
