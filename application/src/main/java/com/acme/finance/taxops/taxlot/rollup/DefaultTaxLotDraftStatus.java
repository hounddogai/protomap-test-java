package com.acme.finance.taxops.taxlot.rollup;

/** Where a default tax lot draft is in its life cycle. */
public enum DefaultTaxLotDraftStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultTaxLotDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
