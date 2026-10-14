package com.acme.finance.investor.fund.tier;

/** Where a global fund variance is in its life cycle. */
public enum GlobalFundVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalFundVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
