package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.cashmgmt.pool.milestone.PoolAudit;
import com.acme.finance.cashmgmt.pool.milestone.PoolRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastSegmentFromAuditBridge {
    private ForecastSegmentFromAuditBridge() {}

    public static Map<String, Double> summarizePoolAuditsForSegment(List<PoolAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastSegment> deriveForecastSegmentsFromAudit(List<PoolAudit> items) {
        List<ForecastSegment> out = new ArrayList<>();
        for (PoolAudit item : items) {
            ForecastSegment derived = ForecastSegments.newForecastSegment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeForecastSegment(ForecastSegment item) {
        return PoolRulePolicies.poolRuleBucket(item.projectedExposure());
    }
}
