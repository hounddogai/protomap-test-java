package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.closeops.reconciliation.audit.ReconciliationPreference;
import com.acme.finance.closeops.reconciliation.audit.ReconciliationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseExceptionFromPreferenceBridge {
    private PeriodCloseExceptionFromPreferenceBridge() {}

    public static Map<String, Double> summarizeReconciliationPreferencesForException(List<ReconciliationPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseException> derivePeriodCloseExceptionsFromPreference(List<ReconciliationPreference> items) {
        List<PeriodCloseException> out = new ArrayList<>();
        for (ReconciliationPreference item : items) {
            PeriodCloseException derived = PeriodCloseExceptions.newPeriodCloseException(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcilePeriodCloseException(PeriodCloseException item) {
        return ReconciliationPreferencePolicies.reconciliationPreferenceWeight(8, true);
    }
}
