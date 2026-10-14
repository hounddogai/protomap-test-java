package com.acme.finance.credit.exposure.manifest;

public final class ExposureManifests {
    private ExposureManifests() {}

    /** Starts a exposure manifest in status planned. */
    public static ExposureManifest newExposureManifest(String code, String label) {
        return new ExposureManifest(code, label, "", 0, 0.0, "", 0.0, 0.0, 0, ExposureManifestStatus.PLANNED);
    }
}
