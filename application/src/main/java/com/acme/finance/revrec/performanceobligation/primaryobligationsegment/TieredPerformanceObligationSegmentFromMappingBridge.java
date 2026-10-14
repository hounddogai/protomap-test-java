package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.revrec.schedule.schedulesummary.LenientScheduleSummaryPolicies;
import com.acme.finance.revrec.schedule.schedulesummary.ScheduleMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPerformanceObligationSegmentFromMappingBridge {
    private TieredPerformanceObligationSegmentFromMappingBridge() {}

    public static Map<String, Double> summarizeScheduleMappingsForSegment(List<ScheduleMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPerformanceObligationSegment> deriveTieredPerformanceObligationSegmentsFromMapping(List<ScheduleMapping> items) {
        List<TieredPerformanceObligationSegment> out = new ArrayList<>();
        for (ScheduleMapping item : items) {
            TieredPerformanceObligationSegment derived = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTieredPerformanceObligationSegment(TieredPerformanceObligationSegment item) {
        return LenientScheduleSummaryPolicies.normalizeLenientScheduleSummaryCode(item.getCode());
    }
}
