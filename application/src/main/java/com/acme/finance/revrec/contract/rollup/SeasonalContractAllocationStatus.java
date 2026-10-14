package com.acme.finance.revrec.contract.rollup;

/** Where a seasonal contract allocation is in its life cycle. */
public enum SeasonalContractAllocationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalContractAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
