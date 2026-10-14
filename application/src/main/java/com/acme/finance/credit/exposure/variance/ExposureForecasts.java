package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;

public final class ExposureForecasts {
    private ExposureForecasts() {}

    /** Starts a exposure forecast in status idle. */
    public static ExposureForecast newExposureForecast(String code, String name) {
        return new ExposureForecast(code, name, new ArrayList<>(), 0, 0, ExposureForecastStatus.IDLE);
    }
}
