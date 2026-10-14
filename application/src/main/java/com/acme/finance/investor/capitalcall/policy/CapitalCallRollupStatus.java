package com.acme.finance.investor.capitalcall.policy;

/** Where a capital call rollup is in its life cycle. */
public enum CapitalCallRollupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CapitalCallRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
