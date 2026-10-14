package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.closeops.consolidation.quota.ConsolidationSummaryPolicies;
import com.acme.finance.closeops.consolidation.quota.SeasonalConsolidationRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualAssignmentFromRollupBridge {
    private AccrualAssignmentFromRollupBridge() {}

    public static Map<String, Double> summarizeSeasonalConsolidationRollupsForAssignment(List<SeasonalConsolidationRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalConsolidationRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualAssignment> deriveAccrualAssignmentsFromRollup(List<SeasonalConsolidationRollup> items) {
        List<AccrualAssignment> out = new ArrayList<>();
        for (SeasonalConsolidationRollup item : items) {
            AccrualAssignment derived = AccrualAssignments.newAccrualAssignment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitAccrualAssignment(AccrualAssignment item) {
        return ConsolidationSummaryPolicies.classifyConsolidationSummary(item.projectedValue());
    }
}
