package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityCheckpoint;
import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityPreferenceFromCheckpointBridge {
    private LiquidityPreferenceFromCheckpointBridge() {}

    public static Map<String, Double> summarizeLiquidityCheckpointsForPreference(List<LiquidityCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityPreference> deriveLiquidityPreferencesFromCheckpoint(List<LiquidityCheckpoint> items) {
        List<LiquidityPreference> out = new ArrayList<>();
        for (LiquidityCheckpoint item : items) {
            LiquidityPreference derived = LiquidityPreferences.newLiquidityPreference(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeLiquidityPreference(LiquidityPreference item) {
        return LiquidityCheckpointPolicies.normalizeLiquidityCheckpointCode(item.getCode());
    }
}
