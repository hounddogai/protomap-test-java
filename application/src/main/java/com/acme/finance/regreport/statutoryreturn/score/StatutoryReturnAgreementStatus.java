package com.acme.finance.regreport.statutoryreturn.score;

/** Where a statutory return agreement is in its life cycle. */
public enum StatutoryReturnAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StatutoryReturnAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
