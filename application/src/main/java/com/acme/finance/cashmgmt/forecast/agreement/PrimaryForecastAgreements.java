package com.acme.finance.cashmgmt.forecast.agreement;

public final class PrimaryForecastAgreements {
    private PrimaryForecastAgreements() {}

    /** Starts a primary forecast agreement in status created. */
    public static PrimaryForecastAgreement newPrimaryForecastAgreement(String code, String name) {
        return new PrimaryForecastAgreement(code, name, "", "", "", 0.0, PrimaryForecastAgreementStatus.CREATED);
    }
}
