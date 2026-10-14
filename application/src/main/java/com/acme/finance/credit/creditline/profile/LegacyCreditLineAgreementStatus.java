package com.acme.finance.credit.creditline.profile;

/** Where a legacy credit line agreement is in its life cycle. */
public enum LegacyCreditLineAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyCreditLineAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
