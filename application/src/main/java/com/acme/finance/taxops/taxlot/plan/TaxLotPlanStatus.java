package com.acme.finance.taxops.taxlot.plan;

/** Where a tax lot plan is in its life cycle. */
public enum TaxLotPlanStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxLotPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
