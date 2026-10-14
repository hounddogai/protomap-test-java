package com.acme.finance.investor.allocation.allocationwindow;

/** Where a global allocation window is in its life cycle. */
public enum GlobalAllocationWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalAllocationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
