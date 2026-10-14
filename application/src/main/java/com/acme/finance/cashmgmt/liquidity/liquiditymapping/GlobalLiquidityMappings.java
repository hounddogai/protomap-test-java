package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public final class GlobalLiquidityMappings {
    private GlobalLiquidityMappings() {}

    /** Starts a global liquidity mapping in status open. */
    public static GlobalLiquidityMapping newGlobalLiquidityMapping(String code, String label) {
        return new GlobalLiquidityMapping(code, label, "", false, 0, GlobalLiquidityMappingStatus.OPEN);
    }
}
