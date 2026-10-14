package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.leasing.paymentschedule.request.PaymentScheduleBudget;
import com.acme.finance.leasing.paymentschedule.request.PaymentScheduleManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalLeaseScoreFromBudgetBridge {
    private RegionalLeaseScoreFromBudgetBridge() {}

    public static Map<String, Double> summarizePaymentScheduleBudgetsForScore(List<PaymentScheduleBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalLeaseScore> deriveRegionalLeaseScoresFromBudget(List<PaymentScheduleBudget> items) {
        List<RegionalLeaseScore> out = new ArrayList<>();
        for (PaymentScheduleBudget item : items) {
            RegionalLeaseScore derived = RegionalLeaseScores.newRegionalLeaseScore(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRegionalLeaseScore(RegionalLeaseScore item) {
        return PaymentScheduleManifestPolicies.normalizePaymentScheduleManifestCode(item.getCode());
    }
}
