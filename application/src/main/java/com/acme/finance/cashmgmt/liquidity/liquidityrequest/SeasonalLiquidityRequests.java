package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

public final class SeasonalLiquidityRequests {
    private SeasonalLiquidityRequests() {}

    /** Starts a seasonal liquidity request in status new. */
    public static SeasonalLiquidityRequest newSeasonalLiquidityRequest(String code, String title) {
        return new SeasonalLiquidityRequest(
                code,
                title,
                "",
                0,
                0.0,
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                SeasonalLiquidityRequestStatus.NEW);
    }
}
