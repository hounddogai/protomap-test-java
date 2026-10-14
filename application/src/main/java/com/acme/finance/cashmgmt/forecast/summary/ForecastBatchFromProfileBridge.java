package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.cashmgmt.sweep.profile.SweepProfile;
import com.acme.finance.cashmgmt.sweep.profile.SweepProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastBatchFromProfileBridge {
    private ForecastBatchFromProfileBridge() {}

    public static Map<String, Double> summarizeSweepProfilesForBatch(List<SweepProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastBatch> deriveForecastBatchesFromProfile(List<SweepProfile> items) {
        List<ForecastBatch> out = new ArrayList<>();
        for (SweepProfile item : items) {
            ForecastBatch derived = ForecastBatches.newForecastBatch(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectForecastBatch(ForecastBatch item) {
        return SweepProfilePolicies.normalizeSweepProfileCode(item.getCode());
    }
}
