package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;

public final class ScheduledLiquidityRollups {
    private ScheduledLiquidityRollups() {}

    /** Starts a scheduled liquidity rollup in status idle. */
    public static ScheduledLiquidityRollup newScheduledLiquidityRollup(String code, String label) {
        return new ScheduledLiquidityRollup(
                code,
                label,
                0,
                0,
                "",
                0.0,
                new ArrayList<>(),
                false,
                0.0,
                0,
                ScheduledLiquidityRollupStatus.IDLE);
    }
}
