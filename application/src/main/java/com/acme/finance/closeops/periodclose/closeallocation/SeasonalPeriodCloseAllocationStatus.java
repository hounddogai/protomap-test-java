package com.acme.finance.closeops.periodclose.closeallocation;

/** Where a seasonal period close allocation is in its life cycle. */
public enum SeasonalPeriodCloseAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalPeriodCloseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
