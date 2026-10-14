package com.acme.finance.fpna.variance.manifest;

public final class ManualVarianceManifests {
    private ManualVarianceManifests() {}

    /** Starts a manual variance manifest in status planned. */
    public static ManualVarianceManifest newManualVarianceManifest(String code, String name) {
        return new ManualVarianceManifest(code, name, 0.0, 0.0, 0, false, "", ManualVarianceManifestStatus.PLANNED);
    }
}
