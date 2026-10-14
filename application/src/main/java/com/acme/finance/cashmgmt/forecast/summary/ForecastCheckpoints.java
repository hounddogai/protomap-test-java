package com.acme.finance.cashmgmt.forecast.summary;

public final class ForecastCheckpoints {
    private ForecastCheckpoints() {}

    /** Starts a forecast checkpoint in status planned. */
    public static ForecastCheckpoint newForecastCheckpoint(String code, String title) {
        return new ForecastCheckpoint(code, title, "", 0.0, 0, "", "", "", "", "", ForecastCheckpointStatus.PLANNED);
    }
}
