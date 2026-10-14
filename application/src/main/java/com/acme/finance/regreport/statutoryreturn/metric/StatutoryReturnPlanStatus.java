package com.acme.finance.regreport.statutoryreturn.metric;

/** Where a statutory return plan is in its life cycle. */
public enum StatutoryReturnPlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
