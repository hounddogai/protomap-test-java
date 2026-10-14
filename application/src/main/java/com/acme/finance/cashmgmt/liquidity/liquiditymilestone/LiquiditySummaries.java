package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public final class LiquiditySummaries {
    private LiquiditySummaries() {}

    /** Starts a liquidity summary in status draft. */
    public static LiquiditySummary newLiquiditySummary(String code, String title) {
        return new LiquiditySummary(code, title, 0, 0, 0.0, 0.0, 0.0, "", "", 0.0, LiquiditySummaryStatus.DRAFT);
    }
}
