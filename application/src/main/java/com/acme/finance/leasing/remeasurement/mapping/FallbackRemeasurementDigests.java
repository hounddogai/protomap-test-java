package com.acme.finance.leasing.remeasurement.mapping;

public final class FallbackRemeasurementDigests {
    private FallbackRemeasurementDigests() {}

    /** Starts a fallback remeasurement digest in status planned. */
    public static FallbackRemeasurementDigest newFallbackRemeasurementDigest(String code, String label) {
        return new FallbackRemeasurementDigest(
                code,
                label,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                0,
                FallbackRemeasurementDigestStatus.PLANNED);
    }
}
