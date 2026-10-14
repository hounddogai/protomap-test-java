package com.acme.finance.spendctl.spendlimit.agreement;

/** Where a spend limit agreement is in its life cycle. */
public enum SpendLimitAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SpendLimitAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
