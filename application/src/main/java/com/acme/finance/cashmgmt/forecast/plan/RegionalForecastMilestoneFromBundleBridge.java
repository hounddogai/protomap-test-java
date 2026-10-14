package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.cashmgmt.sweep.target.GlobalSweepBundle;
import com.acme.finance.cashmgmt.sweep.target.PendingSweepNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalForecastMilestoneFromBundleBridge {
    private RegionalForecastMilestoneFromBundleBridge() {}

    public static Map<String, Double> summarizeGlobalSweepBundlesForMilestone(List<GlobalSweepBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSweepBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalForecastMilestone> deriveRegionalForecastMilestonesFromBundle(List<GlobalSweepBundle> items) {
        List<RegionalForecastMilestone> out = new ArrayList<>();
        for (GlobalSweepBundle item : items) {
            RegionalForecastMilestone derived = RegionalForecastMilestones.newRegionalForecastMilestone(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRegionalForecastMilestone(RegionalForecastMilestone item) {
        return PendingSweepNoticePolicies.normalizePendingSweepNoticeCode(item.getCode());
    }
}
