package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.cashmgmt.sweep.rollup.SweepDraft;
import com.acme.finance.cashmgmt.sweep.rollup.SweepRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingCashPositionForecastFromDraftBridge {
    private RollingCashPositionForecastFromDraftBridge() {}

    public static Map<String, Double> summarizeSweepDraftsForForecast(List<SweepDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingCashPositionForecast> deriveRollingCashPositionForecastsFromDraft(List<SweepDraft> items) {
        List<RollingCashPositionForecast> out = new ArrayList<>();
        for (SweepDraft item : items) {
            RollingCashPositionForecast derived = RollingCashPositionForecasts.newRollingCashPositionForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyRollingCashPositionForecast(RollingCashPositionForecast item) {
        return SweepRollupPolicies.sweepRollupBucket(item.effectiveLoad());
    }
}
