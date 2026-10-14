package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.fpna.allocation.agreement.AllocationAgreementPolicies;
import com.acme.finance.fpna.allocation.agreement.AllocationEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanMetricFromEntryBridge {
    private HeadcountPlanMetricFromEntryBridge() {}

    public static Map<String, Double> summarizeAllocationEntriesForMetric(List<AllocationEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanMetric> deriveHeadcountPlanMetricsFromEntry(List<AllocationEntry> items) {
        List<HeadcountPlanMetric> out = new ArrayList<>();
        for (AllocationEntry item : items) {
            HeadcountPlanMetric derived = HeadcountPlanMetrics.newHeadcountPlanMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreHeadcountPlanMetric(HeadcountPlanMetric item) {
        return AllocationAgreementPolicies.normalizeAllocationAgreementCode(item.getCode());
    }
}
