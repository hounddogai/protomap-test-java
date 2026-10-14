package com.acme.finance.regreport.validation.validationrequest;

public final class RegionalValidationVariances {
    private RegionalValidationVariances() {}

    /** Starts a regional validation variance in status requested. */
    public static RegionalValidationVariance newRegionalValidationVariance(String code, String name) {
        return new RegionalValidationVariance(code, name, "", 0.0, "", "", RegionalValidationVarianceStatus.REQUESTED);
    }
}
