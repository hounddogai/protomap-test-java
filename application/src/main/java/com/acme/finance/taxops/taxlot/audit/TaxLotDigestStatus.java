package com.acme.finance.taxops.taxlot.audit;

/** Where a tax lot digest is in its life cycle. */
public enum TaxLotDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TaxLotDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
