package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;

public final class TieredLiquidityScores {
    private TieredLiquidityScores() {}

    /** Starts a tiered liquidity score in status planned. */
    public static TieredLiquidityScore newTieredLiquidityScore(String code, String title) {
        return new TieredLiquidityScore(
                code,
                title,
                "",
                new ArrayList<>(),
                0,
                0,
                0,
                0,
                0.0,
                0.0,
                0,
                TieredLiquidityScoreStatus.PLANNED);
    }
}
