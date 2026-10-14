package com.acme.finance.cashmgmt.liquidity.profile;

public final class LiquidityExceptions {
    private LiquidityExceptions() {}

    /** Starts a liquidity exception in status new. */
    public static LiquidityException newLiquidityException(String code, String name) {
        return new LiquidityException(code, name, 0.0, "", 0.0, LiquidityExceptionStatus.NEW);
    }
}
