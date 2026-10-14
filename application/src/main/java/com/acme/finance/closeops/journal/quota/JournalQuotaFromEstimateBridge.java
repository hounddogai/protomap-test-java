package com.acme.finance.closeops.journal.quota;

import com.acme.finance.closeops.accrual.estimate.AccrualEstimate;
import com.acme.finance.closeops.accrual.estimate.AccrualRulePolicies;
import com.acme.finance.closeops.elimination.estimate.EliminationEstimate;
import com.acme.finance.closeops.elimination.estimate.EliminationManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalQuotaFromEstimateBridge {
    private JournalQuotaFromEstimateBridge() {}

    public static Map<String, Double> summarizeEliminationEstimatesForQuota(List<EliminationEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<JournalQuota> deriveJournalQuotasFromEstimate(List<EliminationEstimate> items) {
        List<JournalQuota> out = new ArrayList<>();
        for (EliminationEstimate item : items) {
            JournalQuota derived = JournalQuotas.newJournalQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyJournalQuotaExtra(JournalQuota item) {
        return EliminationManifestPolicies.eliminationManifestWeight(3, true);
    }

    public static Map<String, Double> summarizeAccrualEstimatesForQuota(List<AccrualEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<JournalQuota> deriveJournalQuotasFromEstimateExtra(List<AccrualEstimate> items) {
        List<JournalQuota> out = new ArrayList<>();
        for (AccrualEstimate item : items) {
            JournalQuota derived = JournalQuotas.newJournalQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyJournalQuotaAlt(JournalQuota item) {
        return AccrualRulePolicies.accrualRuleWeight(3, true);
    }
}
