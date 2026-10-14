package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.closeops.reconciliation.estimate.ReconciliationWindow;
import com.acme.finance.closeops.reconciliation.estimate.ReconciliationWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationPlanFromWindowBridge {
    private ReconciliationPlanFromWindowBridge() {}

    public static Map<String, Double> summarizeReconciliationWindowsForPlan(List<ReconciliationWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationPlan> deriveReconciliationPlansFromWindow(List<ReconciliationWindow> items) {
        List<ReconciliationPlan> out = new ArrayList<>();
        for (ReconciliationWindow item : items) {
            ReconciliationPlan derived = ReconciliationPlans.newReconciliationPlan(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleReconciliationPlan(ReconciliationPlan item) {
        return ReconciliationWindowPolicies.normalizeReconciliationWindowCode(item.getCode());
    }
}
