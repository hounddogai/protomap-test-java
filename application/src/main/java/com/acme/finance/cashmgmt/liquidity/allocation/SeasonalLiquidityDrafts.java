package com.acme.finance.cashmgmt.liquidity.allocation;

public final class SeasonalLiquidityDrafts {
    private SeasonalLiquidityDrafts() {}

    /** Starts a seasonal liquidity draft in status new. */
    public static SeasonalLiquidityDraft newSeasonalLiquidityDraft(String code, String label) {
        return new SeasonalLiquidityDraft(
                code,
                label,
                0,
                "",
                0.0,
                "",
                0.0,
                0.0,
                0,
                "",
                SeasonalLiquidityDraftStatus.NEW);
    }
}
