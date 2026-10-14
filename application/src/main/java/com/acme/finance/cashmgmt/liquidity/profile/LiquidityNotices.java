package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.HashMap;

public final class LiquidityNotices {
    private LiquidityNotices() {}

    /** Starts a liquidity notice in status proposed. */
    public static LiquidityNotice newLiquidityNotice(String code, String label) {
        return new LiquidityNotice(
                code,
                label,
                0,
                0.0,
                "",
                0,
                new HashMap<>(),
                "",
                "",
                "",
                0,
                LiquidityNoticeStatus.PROPOSED);
    }
}
