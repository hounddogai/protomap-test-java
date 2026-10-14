package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.closeops.reconciliation.reconciliationcycle.ReconciliationProfilePolicies;
import com.acme.finance.closeops.reconciliation.reconciliationcycle.StrictReconciliationWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualTemplateFromWindowBridge {
    private AccrualTemplateFromWindowBridge() {}

    public static Map<String, Double> summarizeStrictReconciliationWindowsForTemplate(List<StrictReconciliationWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictReconciliationWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualTemplate> deriveAccrualTemplatesFromWindow(List<StrictReconciliationWindow> items) {
        List<AccrualTemplate> out = new ArrayList<>();
        for (StrictReconciliationWindow item : items) {
            AccrualTemplate derived = AccrualTemplates.newAccrualTemplate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAccrualTemplate(AccrualTemplate item) {
        return ReconciliationProfilePolicies.reconciliationProfileBucket(item.effectiveExposure());
    }
}
