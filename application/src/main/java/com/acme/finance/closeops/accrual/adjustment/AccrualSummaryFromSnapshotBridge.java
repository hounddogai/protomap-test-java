package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.closeops.consolidation.target.ConsolidationAgreementPolicies;
import com.acme.finance.closeops.consolidation.target.ConsolidationSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualSummaryFromSnapshotBridge {
    private AccrualSummaryFromSnapshotBridge() {}

    public static Map<String, Double> summarizeConsolidationSnapshotsForSummary(List<ConsolidationSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualSummary> deriveAccrualSummariesFromSnapshot(List<ConsolidationSnapshot> items) {
        List<AccrualSummary> out = new ArrayList<>();
        for (ConsolidationSnapshot item : items) {
            AccrualSummary derived = AccrualSummaries.newAccrualSummary(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectAccrualSummary(AccrualSummary item) {
        return ConsolidationAgreementPolicies.consolidationAgreementBucket(item.weightedTotal());
    }
}
