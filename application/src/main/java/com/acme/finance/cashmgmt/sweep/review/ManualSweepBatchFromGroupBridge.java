package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.cashmgmt.sweep.cycle.SeasonalSweepGroup;
import com.acme.finance.cashmgmt.sweep.cycle.SweepRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualSweepBatchFromGroupBridge {
    private ManualSweepBatchFromGroupBridge() {}

    public static Map<String, Double> summarizeSeasonalSweepGroupsForBatch(List<SeasonalSweepGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalSweepGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualSweepBatch> deriveManualSweepBatchesFromGroup(List<SeasonalSweepGroup> items) {
        List<ManualSweepBatch> out = new ArrayList<>();
        for (SeasonalSweepGroup item : items) {
            ManualSweepBatch derived = ManualSweepBatches.newManualSweepBatch(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitManualSweepBatch(ManualSweepBatch item) {
        return SweepRulePolicies.sweepRuleBucket(item.adjustedValue());
    }
}
