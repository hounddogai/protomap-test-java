package com.acme.finance.credit.collateral.agreement;

/** Where a regional collateral agreement is in its life cycle. */
public enum RegionalCollateralAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalCollateralAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
