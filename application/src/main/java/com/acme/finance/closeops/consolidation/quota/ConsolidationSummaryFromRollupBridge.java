package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.closeops.elimination.eliminationcycle.RollingEliminationRollup;
import com.acme.finance.closeops.elimination.eliminationcycle.RollingEliminationRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationSummaryFromRollupBridge {
    private ConsolidationSummaryFromRollupBridge() {}

    public static Map<String, Double> summarizeRollingEliminationRollupsForSummary(List<RollingEliminationRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingEliminationRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationSummary> deriveConsolidationSummariesFromRollup(List<RollingEliminationRollup> items) {
        List<ConsolidationSummary> out = new ArrayList<>();
        for (RollingEliminationRollup item : items) {
            ConsolidationSummary derived = ConsolidationSummaries.newConsolidationSummary(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveConsolidationSummary(ConsolidationSummary item) {
        return RollingEliminationRollupPolicies.normalizeRollingEliminationRollupCode(item.getCode());
    }
}
