package com.acme.finance.credit.collateral.baseline;

public final class CollateralCycles {
    private CollateralCycles() {}

    /** Starts a collateral cycle in status created. */
    public static CollateralCycle newCollateralCycle(String code, String name) {
        return new CollateralCycle(code, name, "", 0.0, 0, CollateralCycleStatus.CREATED);
    }
}
