package com.acme.finance.credit.limitbreach.agreement;

/** Where a strict limit breach agreement is in its life cycle. */
public enum StrictLimitBreachAgreementStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictLimitBreachAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
