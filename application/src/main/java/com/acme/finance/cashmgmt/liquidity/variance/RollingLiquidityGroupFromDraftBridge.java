package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.cashmgmt.forecast.manifest.ForecastManifestPolicies;
import com.acme.finance.cashmgmt.forecast.manifest.RollingForecastDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingLiquidityGroupFromDraftBridge {
    private RollingLiquidityGroupFromDraftBridge() {}

    public static Map<String, Double> summarizeRollingForecastDraftsForGroup(List<RollingForecastDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingForecastDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingLiquidityGroup> deriveRollingLiquidityGroupsFromDraft(List<RollingForecastDraft> items) {
        List<RollingLiquidityGroup> out = new ArrayList<>();
        for (RollingForecastDraft item : items) {
            RollingLiquidityGroup derived = RollingLiquidityGroups.newRollingLiquidityGroup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyRollingLiquidityGroup(RollingLiquidityGroup item) {
        return ForecastManifestPolicies.forecastManifestWeight(2, true);
    }
}
