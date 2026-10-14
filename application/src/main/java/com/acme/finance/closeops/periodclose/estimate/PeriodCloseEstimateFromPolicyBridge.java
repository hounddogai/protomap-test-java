package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.closeops.journal.policy.JournalLedgerPolicies;
import com.acme.finance.closeops.journal.policy.JournalPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseEstimateFromPolicyBridge {
    private PeriodCloseEstimateFromPolicyBridge() {}

    public static Map<String, Double> summarizeJournalPoliciesForEstimate(List<JournalPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseEstimate> derivePeriodCloseEstimatesFromPolicy(List<JournalPolicy> items) {
        List<PeriodCloseEstimate> out = new ArrayList<>();
        for (JournalPolicy item : items) {
            PeriodCloseEstimate derived = PeriodCloseEstimates.newPeriodCloseEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergePeriodCloseEstimate(PeriodCloseEstimate item) {
        return JournalLedgerPolicies.journalLedgerWeight(8, true);
    }
}
