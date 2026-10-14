package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.revrec.schedule.pendingschedulebatch.BatchedScheduleClaim;
import com.acme.finance.revrec.schedule.pendingschedulebatch.ScheduleProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalScheduleMetricFromClaimBridge {
    private SeasonalScheduleMetricFromClaimBridge() {}

    public static Map<String, Double> summarizeBatchedScheduleClaimsForMetric(List<BatchedScheduleClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedScheduleClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalScheduleMetric> deriveSeasonalScheduleMetricsFromClaim(List<BatchedScheduleClaim> items) {
        List<SeasonalScheduleMetric> out = new ArrayList<>();
        for (BatchedScheduleClaim item : items) {
            SeasonalScheduleMetric derived = SeasonalScheduleMetrics.newSeasonalScheduleMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeSeasonalScheduleMetric(SeasonalScheduleMetric item) {
        return ScheduleProposalPolicies.normalizeScheduleProposalCode(item.getCode());
    }
}
