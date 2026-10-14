package com.acme.finance.credit.covenant.covenantclaim;

/** Where a covenant exception is in its life cycle. */
public enum CovenantExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CovenantExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
