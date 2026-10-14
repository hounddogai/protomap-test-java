package com.acme.finance.credit.exposure.segment;

public final class RegionalExposureManifests {
    private RegionalExposureManifests() {}

    /** Starts a regional exposure manifest in status proposed. */
    public static RegionalExposureManifest newRegionalExposureManifest(String code, String label) {
        return new RegionalExposureManifest(
                code,
                label,
                0,
                false,
                0.0,
                0.0,
                0,
                RegionalExposureManifestStatus.PROPOSED);
    }
}
