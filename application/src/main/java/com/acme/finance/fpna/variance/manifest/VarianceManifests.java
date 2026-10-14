package com.acme.finance.fpna.variance.manifest;

public final class VarianceManifests {
    private VarianceManifests() {}

    /** Starts a variance manifest in status idle. */
    public static VarianceManifest newVarianceManifest(String code, String label) {
        return new VarianceManifest(code, label, 0.0, false, "", VarianceManifestStatus.IDLE);
    }
}
