package com.acme.finance.taxops.filing.forecast;

public final class SeasonalFilingManifests {
    private SeasonalFilingManifests() {}

    /** Starts a seasonal filing manifest in status proposed. */
    public static SeasonalFilingManifest newSeasonalFilingManifest(String code, String title) {
        return new SeasonalFilingManifest(code, title, 0.0, "", 0, 0, "", "", SeasonalFilingManifestStatus.PROPOSED);
    }
}
