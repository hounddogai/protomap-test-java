package com.acme.finance.taxops.taxlot.plan;

/** Where a strict tax lot agreement is in its life cycle. */
public enum StrictTaxLotAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictTaxLotAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
