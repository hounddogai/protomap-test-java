package com.acme.finance.cashmgmt.forecast.bundle;

public final class ForecastBundles {
    private ForecastBundles() {}

    /** Starts a forecast bundle in status planned. */
    public static ForecastBundle newForecastBundle(String code, String label) {
        return new ForecastBundle(code, label, 0, "", "", "", false, ForecastBundleStatus.PLANNED);
    }
}
