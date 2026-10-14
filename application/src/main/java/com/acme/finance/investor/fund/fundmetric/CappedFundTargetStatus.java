package com.acme.finance.investor.fund.fundmetric;

/** Where a capped fund target is in its life cycle. */
public enum CappedFundTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedFundTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
