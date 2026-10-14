package com.acme.finance.closeops.accrual.adjustment;

/** Where a legacy accrual adjustment is in its life cycle. */
public enum LegacyAccrualAdjustmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyAccrualAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
