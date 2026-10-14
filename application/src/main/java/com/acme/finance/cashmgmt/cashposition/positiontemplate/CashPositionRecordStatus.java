package com.acme.finance.cashmgmt.cashposition.positiontemplate;

/** Where a cash position record is in its life cycle. */
public enum CashPositionRecordStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CashPositionRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
