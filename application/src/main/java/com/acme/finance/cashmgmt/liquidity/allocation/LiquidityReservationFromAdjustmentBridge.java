package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.cashmgmt.liquidity.variance.DefaultLiquidityAdjustment;
import com.acme.finance.cashmgmt.liquidity.variance.DefaultLiquidityAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityReservationFromAdjustmentBridge {
    private LiquidityReservationFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeDefaultLiquidityAdjustmentsForReservation(List<DefaultLiquidityAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultLiquidityAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityReservation> deriveLiquidityReservationsFromAdjustment(List<DefaultLiquidityAdjustment> items) {
        List<LiquidityReservation> out = new ArrayList<>();
        for (DefaultLiquidityAdjustment item : items) {
            LiquidityReservation derived = LiquidityReservations.newLiquidityReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignLiquidityReservation(LiquidityReservation item) {
        return DefaultLiquidityAdjustmentPolicies.defaultLiquidityAdjustmentBucket(item.adjustedVolume());
    }
}
