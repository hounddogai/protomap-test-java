package com.acme.finance.credit.exposure.exposuresegment;

public final class LenientExposureManifests {
    private LenientExposureManifests() {}

    /** Starts a lenient exposure manifest in status created. */
    public static LenientExposureManifest newLenientExposureManifest(String code, String name) {
        return new LenientExposureManifest(code, name, 0.0, 0.0, 0.0, LenientExposureManifestStatus.CREATED);
    }
}
