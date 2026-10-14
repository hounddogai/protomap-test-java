package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.leasing.rightofuse.allocation.ScheduledRightOfUseMetric;
import com.acme.finance.leasing.rightofuse.allocation.ScheduledRightOfUseMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalRightOfUseAuditFromMetricBridge {
    private SeasonalRightOfUseAuditFromMetricBridge() {}

    public static Map<String, Double> summarizeScheduledRightOfUseMetricsForAudit(List<ScheduledRightOfUseMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledRightOfUseMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalRightOfUseAudit> deriveSeasonalRightOfUseAuditsFromMetric(List<ScheduledRightOfUseMetric> items) {
        List<SeasonalRightOfUseAudit> out = new ArrayList<>();
        for (ScheduledRightOfUseMetric item : items) {
            SeasonalRightOfUseAudit derived = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankSeasonalRightOfUseAudit(SeasonalRightOfUseAudit item) {
        return ScheduledRightOfUseMetricPolicies.scheduledRightOfUseMetricBucket(item.projectedExposure());
    }
}
