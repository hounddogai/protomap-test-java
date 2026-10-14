package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.cashmgmt.cashposition.request.CashPositionCheckpointPolicies;
import com.acme.finance.cashmgmt.cashposition.request.CashPositionProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityMilestoneFromProfileBridge {
    private LiquidityMilestoneFromProfileBridge() {}

    public static Map<String, Double> summarizeCashPositionProfilesForMilestone(List<CashPositionProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityMilestone> deriveLiquidityMilestonesFromProfile(List<CashPositionProfile> items) {
        List<LiquidityMilestone> out = new ArrayList<>();
        for (CashPositionProfile item : items) {
            LiquidityMilestone derived = LiquidityMilestones.newLiquidityMilestone(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeLiquidityMilestone(LiquidityMilestone item) {
        return CashPositionCheckpointPolicies.cashPositionCheckpointBucket(item.weightedLoad());
    }
}
