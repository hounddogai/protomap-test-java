package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualLiquidityMetricWorkflows {
    private ManualLiquidityMetricWorkflows() {}

    public static ManualLiquidityMetricWorkflow newManualLiquidityMetricWorkflow(ManualLiquidityMetricStore store, Clock clock) {
        return new ManualLiquidityMetricWorkflow(
                store,
                ManualLiquidityMetricRules.defaultManualLiquidityMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
