package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingLiquidityGroupReports {
    private RollingLiquidityGroupReports() {}

    public static RollingLiquidityGroupReport buildRollingLiquidityGroupReport(String title, List<RollingLiquidityGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingLiquidityGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingLiquidityGroupReport(title, totals, counts, clock.now());
    }
}
