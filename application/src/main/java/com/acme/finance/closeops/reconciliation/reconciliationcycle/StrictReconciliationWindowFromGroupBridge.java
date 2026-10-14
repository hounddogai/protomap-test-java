package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.closeops.reconciliation.group.FallbackReconciliationGroup;
import com.acme.finance.closeops.reconciliation.group.ReconciliationManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictReconciliationWindowFromGroupBridge {
    private StrictReconciliationWindowFromGroupBridge() {}

    public static Map<String, Double> summarizeFallbackReconciliationGroupsForWindow(List<FallbackReconciliationGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackReconciliationGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictReconciliationWindow> deriveStrictReconciliationWindowsFromGroup(List<FallbackReconciliationGroup> items) {
        List<StrictReconciliationWindow> out = new ArrayList<>();
        for (FallbackReconciliationGroup item : items) {
            StrictReconciliationWindow derived = StrictReconciliationWindows.newStrictReconciliationWindow(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyStrictReconciliationWindow(StrictReconciliationWindow item) {
        return ReconciliationManifestPolicies.classifyReconciliationManifest(item.adjustedTotal());
    }
}
