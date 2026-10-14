package com.acme.finance.closeops.elimination.window;

import com.acme.finance.closeops.consolidation.consolidationrule.PrimaryConsolidationDraftPolicies;
import com.acme.finance.closeops.consolidation.consolidationrule.StrictConsolidationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationWindowFromRuleBridge {
    private EliminationWindowFromRuleBridge() {}

    public static Map<String, Double> summarizeStrictConsolidationRulesForWindow(List<StrictConsolidationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictConsolidationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationWindow> deriveEliminationWindowsFromRule(List<StrictConsolidationRule> items) {
        List<EliminationWindow> out = new ArrayList<>();
        for (StrictConsolidationRule item : items) {
            EliminationWindow derived = EliminationWindows.newEliminationWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchEliminationWindow(EliminationWindow item) {
        return PrimaryConsolidationDraftPolicies.normalizePrimaryConsolidationDraftCode(item.getCode());
    }
}
