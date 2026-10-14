package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.cashmgmt.sweep.score.SweepBudget;
import com.acme.finance.cashmgmt.sweep.score.SweepScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledLiquidityProfileFromBudgetBridge {
    private ScheduledLiquidityProfileFromBudgetBridge() {}

    public static Map<String, Double> summarizeSweepBudgetsForProfile(List<SweepBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledLiquidityProfile> deriveScheduledLiquidityProfilesFromBudget(List<SweepBudget> items) {
        List<ScheduledLiquidityProfile> out = new ArrayList<>();
        for (SweepBudget item : items) {
            ScheduledLiquidityProfile derived = ScheduledLiquidityProfiles.newScheduledLiquidityProfile(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScheduledLiquidityProfile(ScheduledLiquidityProfile item) {
        return SweepScorePolicies.normalizeSweepScoreCode(item.getCode());
    }
}
