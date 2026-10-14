package com.acme.finance.credit.covenant.agreement;

/** Where a covenant agreement is in its life cycle. */
public enum CovenantAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CovenantAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
