package com.acme.finance.taxops.taxlot.exception;

/** Where a tax lot exception is in its life cycle. */
public enum TaxLotExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TaxLotExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
