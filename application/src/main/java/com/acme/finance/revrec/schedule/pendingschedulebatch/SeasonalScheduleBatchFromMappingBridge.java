package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.revrec.schedule.schedulesummary.ScheduleMapping;
import com.acme.finance.revrec.schedule.schedulesummary.ScheduleMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalScheduleBatchFromMappingBridge {
    private SeasonalScheduleBatchFromMappingBridge() {}

    public static Map<String, Double> summarizeScheduleMappingsForBatch(List<ScheduleMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalScheduleBatch> deriveSeasonalScheduleBatchesFromMapping(List<ScheduleMapping> items) {
        List<SeasonalScheduleBatch> out = new ArrayList<>();
        for (ScheduleMapping item : items) {
            SeasonalScheduleBatch derived = SeasonalScheduleBatches.newSeasonalScheduleBatch(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileSeasonalScheduleBatch(SeasonalScheduleBatch item) {
        return ScheduleMappingPolicies.normalizeScheduleMappingCode(item.getCode());
    }
}
