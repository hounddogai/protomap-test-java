package com.acme.finance.cashmgmt.liquidity.digest;

public final class LiquiditySegments {
    private LiquiditySegments() {}

    /** Starts a liquidity segment in status draft. */
    public static LiquiditySegment newLiquiditySegment(String code, String name) {
        return new LiquiditySegment(code, name, 0.0, "", "", 0, "", LiquiditySegmentStatus.DRAFT);
    }
}
