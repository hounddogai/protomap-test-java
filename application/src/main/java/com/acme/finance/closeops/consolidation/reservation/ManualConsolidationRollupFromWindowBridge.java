package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.closeops.consolidation.plan.ConsolidationWindow;
import com.acme.finance.closeops.consolidation.plan.ConsolidationWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualConsolidationRollupFromWindowBridge {
    private ManualConsolidationRollupFromWindowBridge() {}

    public static Map<String, Double> summarizeConsolidationWindowsForRollup(List<ConsolidationWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualConsolidationRollup> deriveManualConsolidationRollupsFromWindow(List<ConsolidationWindow> items) {
        List<ManualConsolidationRollup> out = new ArrayList<>();
        for (ConsolidationWindow item : items) {
            ManualConsolidationRollup derived = ManualConsolidationRollups.newManualConsolidationRollup(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankManualConsolidationRollup(ManualConsolidationRollup item) {
        return ConsolidationWindowPolicies.normalizeConsolidationWindowCode(item.getCode());
    }
}
