package com.acme.finance.cashmgmt.forecast.manifest;

public final class ForecastManifests {
    private ForecastManifests() {}

    /** Starts a forecast manifest in status open. */
    public static ForecastManifest newForecastManifest(String code, String name) {
        return new ForecastManifest(code, name, "", "", "", 0.0, ForecastManifestStatus.OPEN);
    }
}
