package com.acme.finance.fpna.driver.driveragreement;

/** Where a capped driver agreement is in its life cycle. */
public enum CappedDriverAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedDriverAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
