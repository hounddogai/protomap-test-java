package com.acme.finance.regreport.filing.ledger;

/** Where a regional filing estimate is in its life cycle. */
public enum RegionalFilingEstimateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalFilingEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
