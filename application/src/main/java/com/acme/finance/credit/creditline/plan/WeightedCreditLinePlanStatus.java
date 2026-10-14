package com.acme.finance.credit.creditline.plan;

/** Where a weighted credit line plan is in its life cycle. */
public enum WeightedCreditLinePlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedCreditLinePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
