package com.acme.finance.credit.collateral.cycle;

public final class SeasonalCollateralCycles {
    private SeasonalCollateralCycles() {}

    /** Starts a seasonal collateral cycle in status proposed. */
    public static SeasonalCollateralCycle newSeasonalCollateralCycle(String code, String label) {
        return new SeasonalCollateralCycle(code, label, "", "", 0.0, SeasonalCollateralCycleStatus.PROPOSED);
    }
}
