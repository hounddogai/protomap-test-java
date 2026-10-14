package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.closeops.reconciliation.reservation.ReconciliationAllocation;
import com.acme.finance.closeops.reconciliation.reservation.ReconciliationAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAccrualPreferenceFromAllocationBridge {
    private LegacyAccrualPreferenceFromAllocationBridge() {}

    public static Map<String, Double> summarizeReconciliationAllocationsForPreference(List<ReconciliationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAccrualPreference> deriveLegacyAccrualPreferencesFromAllocation(List<ReconciliationAllocation> items) {
        List<LegacyAccrualPreference> out = new ArrayList<>();
        for (ReconciliationAllocation item : items) {
            LegacyAccrualPreference derived = LegacyAccrualPreferences.newLegacyAccrualPreference(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planLegacyAccrualPreference(LegacyAccrualPreference item) {
        return ReconciliationAllocationPolicies.reconciliationAllocationWeight(5, true);
    }
}
