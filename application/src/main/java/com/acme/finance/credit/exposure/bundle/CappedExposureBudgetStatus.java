package com.acme.finance.credit.exposure.bundle;

/** Where a capped exposure budget is in its life cycle. */
public enum CappedExposureBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedExposureBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
