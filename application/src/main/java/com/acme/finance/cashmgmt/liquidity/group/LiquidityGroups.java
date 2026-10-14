package com.acme.finance.cashmgmt.liquidity.group;

import java.util.HashMap;

public final class LiquidityGroups {
    private LiquidityGroups() {}

    /** Starts a liquidity group in status proposed. */
    public static LiquidityGroup newLiquidityGroup(String code, String title) {
        return new LiquidityGroup(code, title, 0, 0.0, new HashMap<>(), false, "", LiquidityGroupStatus.PROPOSED);
    }
}
