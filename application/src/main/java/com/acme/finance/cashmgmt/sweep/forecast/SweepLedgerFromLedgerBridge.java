package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.cashmgmt.liquidity.milestone.GlobalLiquidityLedger;
import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepLedgerFromLedgerBridge {
    private SweepLedgerFromLedgerBridge() {}

    public static Map<String, Double> summarizeGlobalLiquidityLedgersForLedger(List<GlobalLiquidityLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalLiquidityLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SweepLedger> deriveSweepLedgersFromLedger(List<GlobalLiquidityLedger> items) {
        List<SweepLedger> out = new ArrayList<>();
        for (GlobalLiquidityLedger item : items) {
            SweepLedger derived = SweepLedgers.newSweepLedger(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleSweepLedger(SweepLedger item) {
        return LiquidityMilestonePolicies.normalizeLiquidityMilestoneCode(item.getCode());
    }
}
