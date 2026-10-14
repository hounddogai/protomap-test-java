package com.acme.finance.taxops.taxreturn.plan;

/** Where a tax return plan is in its life cycle. */
public enum TaxReturnPlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
