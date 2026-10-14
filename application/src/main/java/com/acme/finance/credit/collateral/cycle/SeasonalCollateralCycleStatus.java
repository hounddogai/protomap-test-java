package com.acme.finance.credit.collateral.cycle;

/** Where a seasonal collateral cycle is in its life cycle. */
public enum SeasonalCollateralCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalCollateralCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
