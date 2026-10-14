package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;

public final class ForecastAgreements {
    private ForecastAgreements() {}

    /** Starts a forecast agreement in status open. */
    public static ForecastAgreement newForecastAgreement(String code, String label) {
        return new ForecastAgreement(
                code,
                label,
                0.0,
                new ArrayList<>(),
                0.0,
                0,
                0.0,
                "",
                false,
                0,
                ForecastAgreementStatus.OPEN);
    }
}
