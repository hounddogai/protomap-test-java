package com.acme.finance.credit.collateral.collateralthreshold;

public final class LegacyCollateralEntries {
    private LegacyCollateralEntries() {}

    /** Starts a legacy collateral entry in status planned. */
    public static LegacyCollateralEntry newLegacyCollateralEntry(String code, String label) {
        return new LegacyCollateralEntry(
                code,
                label,
                0,
                false,
                0,
                0.0,
                0.0,
                0,
                "",
                "",
                LegacyCollateralEntryStatus.PLANNED);
    }
}
