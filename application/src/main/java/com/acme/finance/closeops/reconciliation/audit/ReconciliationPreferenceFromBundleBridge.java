package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.closeops.periodclose.estimate.PeriodCloseBundle;
import com.acme.finance.closeops.periodclose.estimate.PeriodCloseEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationPreferenceFromBundleBridge {
    private ReconciliationPreferenceFromBundleBridge() {}

    public static Map<String, Double> summarizePeriodCloseBundlesForPreference(List<PeriodCloseBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationPreference> deriveReconciliationPreferencesFromBundle(List<PeriodCloseBundle> items) {
        List<ReconciliationPreference> out = new ArrayList<>();
        for (PeriodCloseBundle item : items) {
            ReconciliationPreference derived = ReconciliationPreferences.newReconciliationPreference(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateReconciliationPreference(ReconciliationPreference item) {
        return PeriodCloseEstimatePolicies.periodCloseEstimateWeight(6, true);
    }
}
