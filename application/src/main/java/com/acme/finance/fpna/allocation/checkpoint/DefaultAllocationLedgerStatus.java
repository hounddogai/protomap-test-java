package com.acme.finance.fpna.allocation.checkpoint;

/** Where a default allocation ledger is in its life cycle. */
public enum DefaultAllocationLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultAllocationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
