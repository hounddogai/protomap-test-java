package com.acme.finance.cashmgmt.liquidity.mapping;

public final class LiquidityMappings {
    private LiquidityMappings() {}

    /** Starts a liquidity mapping in status open. */
    public static LiquidityMapping newLiquidityMapping(String code, String title) {
        return new LiquidityMapping(code, title, "", 0.0, "", "", 0.0, LiquidityMappingStatus.OPEN);
    }
}
