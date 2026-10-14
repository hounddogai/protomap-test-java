package com.acme.finance.taxops.taxlot.exception;

/** Where a tax lot slot is in its life cycle. */
public enum TaxLotSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TaxLotSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
