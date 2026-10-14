package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.closeops.accrual.summary.AccrualReservation;
import com.acme.finance.closeops.accrual.summary.StrictAccrualSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationSummaryFromReservationBridge {
    private ReconciliationSummaryFromReservationBridge() {}

    public static Map<String, Double> summarizeAccrualReservationsForSummary(List<AccrualReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationSummary> deriveReconciliationSummariesFromReservation(List<AccrualReservation> items) {
        List<ReconciliationSummary> out = new ArrayList<>();
        for (AccrualReservation item : items) {
            ReconciliationSummary derived = ReconciliationSummaries.newReconciliationSummary(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceReconciliationSummary(ReconciliationSummary item) {
        return StrictAccrualSummaryPolicies.strictAccrualSummaryWeight(5, true);
    }
}
