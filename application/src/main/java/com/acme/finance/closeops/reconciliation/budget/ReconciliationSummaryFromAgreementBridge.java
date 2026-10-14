package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.closeops.periodclose.agreement.PendingPeriodCloseClaimPolicies;
import com.acme.finance.closeops.periodclose.agreement.PeriodCloseAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationSummaryFromAgreementBridge {
    private ReconciliationSummaryFromAgreementBridge() {}

    public static Map<String, Double> summarizePeriodCloseAgreementsForSummary(List<PeriodCloseAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationSummary> deriveReconciliationSummariesFromAgreement(List<PeriodCloseAgreement> items) {
        List<ReconciliationSummary> out = new ArrayList<>();
        for (PeriodCloseAgreement item : items) {
            ReconciliationSummary derived = ReconciliationSummaries.newReconciliationSummary(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveReconciliationSummary(ReconciliationSummary item) {
        return PendingPeriodCloseClaimPolicies.pendingPeriodCloseClaimWeight(2, true);
    }
}
