package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.closeops.consolidation.quota.ConsolidationSummary;
import com.acme.finance.closeops.consolidation.quota.ConsolidationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictConsolidationTargetFromSummaryBridge {
    private StrictConsolidationTargetFromSummaryBridge() {}

    public static Map<String, Double> summarizeConsolidationSummariesForTarget(List<ConsolidationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictConsolidationTarget> deriveStrictConsolidationTargetsFromSummary(List<ConsolidationSummary> items) {
        List<StrictConsolidationTarget> out = new ArrayList<>();
        for (ConsolidationSummary item : items) {
            StrictConsolidationTarget derived = StrictConsolidationTargets.newStrictConsolidationTarget(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectStrictConsolidationTarget(StrictConsolidationTarget item) {
        return ConsolidationSummaryPolicies.classifyConsolidationSummary(item.effectiveLoad());
    }
}
