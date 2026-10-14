package com.acme.finance.credit.creditline.target;

/** Where a credit line request is in its life cycle. */
public enum CreditLineRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CreditLineRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
