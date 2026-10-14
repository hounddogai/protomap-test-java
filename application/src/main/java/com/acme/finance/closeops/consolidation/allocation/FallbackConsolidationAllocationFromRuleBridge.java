package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.closeops.consolidation.pendingconsolidationrule.GlobalConsolidationRollupPolicies;
import com.acme.finance.closeops.consolidation.pendingconsolidationrule.LenientConsolidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackConsolidationAllocationFromRuleBridge {
    private FallbackConsolidationAllocationFromRuleBridge() {}

    public static Map<String, Double> summarizeLenientConsolidationRulesForAllocation(List<LenientConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackConsolidationAllocation> deriveFallbackConsolidationAllocationsFromRule(List<LenientConsolidationRule> items) {
        List<FallbackConsolidationAllocation> out = new ArrayList<>();
        for (LenientConsolidationRule item : items) {
            FallbackConsolidationAllocation derived = FallbackConsolidationAllocations.newFallbackConsolidationAllocation(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankFallbackConsolidationAllocation(FallbackConsolidationAllocation item) {
        return GlobalConsolidationRollupPolicies.normalizeGlobalConsolidationRollupCode(item.getCode());
    }
}
