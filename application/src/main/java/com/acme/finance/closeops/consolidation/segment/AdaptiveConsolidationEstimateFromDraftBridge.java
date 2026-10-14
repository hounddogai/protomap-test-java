package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.closeops.accrual.draft.AccrualDraft;
import com.acme.finance.closeops.accrual.draft.AccrualMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveConsolidationEstimateFromDraftBridge {
    private AdaptiveConsolidationEstimateFromDraftBridge() {}

    public static Map<String, Double> summarizeAccrualDraftsForEstimate(List<AccrualDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveConsolidationEstimate> deriveAdaptiveConsolidationEstimatesFromDraft(List<AccrualDraft> items) {
        List<AdaptiveConsolidationEstimate> out = new ArrayList<>();
        for (AccrualDraft item : items) {
            AdaptiveConsolidationEstimate derived = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitAdaptiveConsolidationEstimate(AdaptiveConsolidationEstimate item) {
        return AccrualMetricPolicies.normalizeAccrualMetricCode(item.getCode());
    }
}
