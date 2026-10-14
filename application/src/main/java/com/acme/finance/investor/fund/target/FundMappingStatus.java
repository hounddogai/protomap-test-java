package com.acme.finance.investor.fund.target;

/** Where a fund mapping is in its life cycle. */
public enum FundMappingStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FundMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
