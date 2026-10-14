package com.acme.finance.closeops.accrual.accrualledger;

/** Where a seasonal accrual assignment is in its life cycle. */
public enum SeasonalAccrualAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalAccrualAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
