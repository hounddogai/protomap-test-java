package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityReservationReports {
    private LiquidityReservationReports() {}

    public static LiquidityReservationReport buildLiquidityReservationReport(String title, List<LiquidityReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityReservationReport(title, totals, counts, clock.now());
    }
}
