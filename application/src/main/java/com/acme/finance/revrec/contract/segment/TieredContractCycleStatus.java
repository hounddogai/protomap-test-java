package com.acme.finance.revrec.contract.segment;

/** Where a tiered contract cycle is in its life cycle. */
public enum TieredContractCycleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredContractCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
