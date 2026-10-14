package com.acme.finance.cashmgmt.forecast.threshold;

public final class ForecastDigests {
    private ForecastDigests() {}

    /** Starts a forecast digest in status planned. */
    public static ForecastDigest newForecastDigest(String code, String label) {
        return new ForecastDigest(code, label, 0.0, "", "", 0.0, 0, 0.0, ForecastDigestStatus.PLANNED);
    }
}
