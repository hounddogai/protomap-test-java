package com.acme.finance.regreport.validation.validationrequest;

/** Where a regional validation variance is in its life cycle. */
public enum RegionalValidationVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalValidationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
