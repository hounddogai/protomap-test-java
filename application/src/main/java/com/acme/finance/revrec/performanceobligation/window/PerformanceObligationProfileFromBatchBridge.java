package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.revrec.schedule.batch.ScheduleBatch;
import com.acme.finance.revrec.schedule.batch.ScheduleOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationProfileFromBatchBridge {
    private PerformanceObligationProfileFromBatchBridge() {}

    public static Map<String, Double> summarizeScheduleBatchesForProfile(List<ScheduleBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationProfile> derivePerformanceObligationProfilesFromBatch(List<ScheduleBatch> items) {
        List<PerformanceObligationProfile> out = new ArrayList<>();
        for (ScheduleBatch item : items) {
            PerformanceObligationProfile derived = PerformanceObligationProfiles.newPerformanceObligationProfile(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computePerformanceObligationProfile(PerformanceObligationProfile item) {
        return ScheduleOverridePolicies.classifyScheduleOverride(item.netTotal());
    }
}
