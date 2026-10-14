package com.acme.finance.cashmgmt.liquidity.variance;

public final class StrictLiquidityNotices {
    private StrictLiquidityNotices() {}

    /** Starts a strict liquidity notice in status created. */
    public static StrictLiquidityNotice newStrictLiquidityNotice(String code, String name) {
        return new StrictLiquidityNotice(
                code,
                name,
                "",
                false,
                0,
                0,
                0.0,
                0,
                0,
                0,
                0,
                StrictLiquidityNoticeStatus.CREATED);
    }
}
