package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.cashmgmt.sweep.sweeppolicy.AdaptiveSweepGroupPolicies;
import com.acme.finance.cashmgmt.sweep.sweeppolicy.RollingSweepAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingForecastRecordFromAllocationBridge {
    private RollingForecastRecordFromAllocationBridge() {}

    public static Map<String, Double> summarizeRollingSweepAllocationsForRecord(List<RollingSweepAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingSweepAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingForecastRecord> deriveRollingForecastRecordsFromAllocation(List<RollingSweepAllocation> items) {
        List<RollingForecastRecord> out = new ArrayList<>();
        for (RollingSweepAllocation item : items) {
            RollingForecastRecord derived = RollingForecastRecords.newRollingForecastRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRollingForecastRecord(RollingForecastRecord item) {
        return AdaptiveSweepGroupPolicies.adaptiveSweepGroupBucket(item.effectiveLoad());
    }
}
