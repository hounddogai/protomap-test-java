package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.revrec.schedule.pendingschedulebatch.BatchedScheduleClaim;
import com.acme.finance.revrec.schedule.pendingschedulebatch.ScheduleProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPerformanceObligationGroupFromClaimBridge {
    private FallbackPerformanceObligationGroupFromClaimBridge() {}

    public static Map<String, Double> summarizeBatchedScheduleClaimsForGroup(List<BatchedScheduleClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedScheduleClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPerformanceObligationGroup> deriveFallbackPerformanceObligationGroupsFromClaim(List<BatchedScheduleClaim> items) {
        List<FallbackPerformanceObligationGroup> out = new ArrayList<>();
        for (BatchedScheduleClaim item : items) {
            FallbackPerformanceObligationGroup derived = FallbackPerformanceObligationGroups.newFallbackPerformanceObligationGroup(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateFallbackPerformanceObligationGroup(FallbackPerformanceObligationGroup item) {
        return ScheduleProposalPolicies.normalizeScheduleProposalCode(item.getCode());
    }
}
