package com.acme.finance.cashmgmt.forecast.bundle;

public final class ForecastNotices {
    private ForecastNotices() {}

    /** Starts a forecast notice in status proposed. */
    public static ForecastNotice newForecastNotice(String code, String label) {
        return new ForecastNotice(code, label, 0.0, "", "", 0, "", 0, 0.0, "", 0.0, ForecastNoticeStatus.PROPOSED);
    }
}
