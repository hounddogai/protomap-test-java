package com.acme.finance.closeops.accrual.window;

import com.acme.finance.closeops.consolidation.bundle.ConsolidationRollup;
import com.acme.finance.closeops.consolidation.bundle.ConsolidationRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingAccrualWindowFromRollupBridge {
    private RollingAccrualWindowFromRollupBridge() {}

    public static Map<String, Double> summarizeConsolidationRollupsForWindow(List<ConsolidationRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingAccrualWindow> deriveRollingAccrualWindowsFromRollup(List<ConsolidationRollup> items) {
        List<RollingAccrualWindow> out = new ArrayList<>();
        for (ConsolidationRollup item : items) {
            RollingAccrualWindow derived = RollingAccrualWindows.newRollingAccrualWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRollingAccrualWindow(RollingAccrualWindow item) {
        return ConsolidationRollupPolicies.consolidationRollupBucket(item.adjustedTotal());
    }
}
