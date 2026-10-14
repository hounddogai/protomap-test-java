package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;

public final class RollingDeferralForecasts {
    private RollingDeferralForecasts() {}

    /** Starts a rolling deferral forecast in status idle. */
    public static RollingDeferralForecast newRollingDeferralForecast(String code, String title) {
        return new RollingDeferralForecast(
                code,
                title,
                false,
                0.0,
                new ArrayList<>(),
                0.0,
                0,
                RollingDeferralForecastStatus.IDLE);
    }
}
