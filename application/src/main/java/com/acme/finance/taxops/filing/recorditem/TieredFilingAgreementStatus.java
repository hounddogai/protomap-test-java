package com.acme.finance.taxops.filing.recorditem;

/** Where a tiered filing agreement is in its life cycle. */
public enum TieredFilingAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredFilingAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
