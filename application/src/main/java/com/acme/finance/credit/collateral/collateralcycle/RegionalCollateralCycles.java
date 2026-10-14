package com.acme.finance.credit.collateral.collateralcycle;

public final class RegionalCollateralCycles {
    private RegionalCollateralCycles() {}

    /** Starts a regional collateral cycle in status requested. */
    public static RegionalCollateralCycle newRegionalCollateralCycle(String code, String label) {
        return new RegionalCollateralCycle(
                code,
                label,
                "",
                0.0,
                0.0,
                "",
                0,
                false,
                false,
                0,
                RegionalCollateralCycleStatus.REQUESTED);
    }
}
