package com.acme.finance.credit.rating.metric;

import com.acme.finance.credit.covenant.milestone.FallbackCovenantAssignment;
import com.acme.finance.credit.covenant.milestone.FallbackCovenantAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingRatingMetricFromAssignmentBridge {
    private PendingRatingMetricFromAssignmentBridge() {}

    public static Map<String, Double> summarizeFallbackCovenantAssignmentsForMetric(List<FallbackCovenantAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCovenantAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingRatingMetric> derivePendingRatingMetricsFromAssignment(List<FallbackCovenantAssignment> items) {
        List<PendingRatingMetric> out = new ArrayList<>();
        for (FallbackCovenantAssignment item : items) {
            PendingRatingMetric derived = PendingRatingMetrics.newPendingRatingMetric(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settlePendingRatingMetric(PendingRatingMetric item) {
        return FallbackCovenantAssignmentPolicies.fallbackCovenantAssignmentWeight(4, true);
    }
}
