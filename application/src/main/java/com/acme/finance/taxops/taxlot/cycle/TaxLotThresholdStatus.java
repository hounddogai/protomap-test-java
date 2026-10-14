package com.acme.finance.taxops.taxlot.cycle;

/** Where a tax lot threshold is in its life cycle. */
public enum TaxLotThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TaxLotThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
