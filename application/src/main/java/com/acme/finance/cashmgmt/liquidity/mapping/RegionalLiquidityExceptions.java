package com.acme.finance.cashmgmt.liquidity.mapping;

public final class RegionalLiquidityExceptions {
    private RegionalLiquidityExceptions() {}

    /** Starts a regional liquidity exception in status proposed. */
    public static RegionalLiquidityException newRegionalLiquidityException(String code, String name) {
        return new RegionalLiquidityException(code, name, 0, "", 0, RegionalLiquidityExceptionStatus.PROPOSED);
    }
}
