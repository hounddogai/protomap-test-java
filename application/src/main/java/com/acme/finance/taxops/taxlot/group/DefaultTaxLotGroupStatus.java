package com.acme.finance.taxops.taxlot.group;

/** Where a default tax lot group is in its life cycle. */
public enum DefaultTaxLotGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultTaxLotGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
