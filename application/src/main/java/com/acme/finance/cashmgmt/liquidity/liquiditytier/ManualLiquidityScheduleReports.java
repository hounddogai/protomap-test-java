package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLiquidityScheduleReports {
    private ManualLiquidityScheduleReports() {}

    public static ManualLiquidityScheduleReport buildManualLiquidityScheduleReport(String title, List<ManualLiquiditySchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualLiquiditySchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualLiquidityScheduleReport(title, totals, counts, clock.now());
    }
}
