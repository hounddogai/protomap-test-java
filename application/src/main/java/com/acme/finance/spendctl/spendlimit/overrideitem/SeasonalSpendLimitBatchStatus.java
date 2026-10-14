package com.acme.finance.spendctl.spendlimit.overrideitem;

/** Where a seasonal spend limit batch is in its life cycle. */
public enum SeasonalSpendLimitBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalSpendLimitBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
