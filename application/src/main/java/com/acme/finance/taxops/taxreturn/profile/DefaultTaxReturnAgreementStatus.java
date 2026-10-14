package com.acme.finance.taxops.taxreturn.profile;

/** Where a default tax return agreement is in its life cycle. */
public enum DefaultTaxReturnAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultTaxReturnAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
