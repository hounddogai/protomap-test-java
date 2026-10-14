package com.acme.finance.regreport.statutoryreturn.threshold;

/** Where a capped statutory return variance is in its life cycle. */
public enum CappedStatutoryReturnVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedStatutoryReturnVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
