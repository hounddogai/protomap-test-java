package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.closeops.consolidation.profile.ConsolidationProfile;
import com.acme.finance.closeops.consolidation.profile.ConsolidationProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationEstimateFromProfileBridge {
    private ReconciliationEstimateFromProfileBridge() {}

    public static Map<String, Double> summarizeConsolidationProfilesForEstimate(List<ConsolidationProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationEstimate> deriveReconciliationEstimatesFromProfile(List<ConsolidationProfile> items) {
        List<ReconciliationEstimate> out = new ArrayList<>();
        for (ConsolidationProfile item : items) {
            ReconciliationEstimate derived = ReconciliationEstimates.newReconciliationEstimate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreReconciliationEstimate(ReconciliationEstimate item) {
        return ConsolidationProfilePolicies.consolidationProfileBucket(item.effectiveLoad());
    }
}
