package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.cashmgmt.sweep.allocation.AdaptiveSweepScore;
import com.acme.finance.cashmgmt.sweep.allocation.SweepAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveBankStatementQuotaFromScoreBridge {
    private AdaptiveBankStatementQuotaFromScoreBridge() {}

    public static Map<String, Double> summarizeAdaptiveSweepScoresForQuota(List<AdaptiveSweepScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveSweepScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveBankStatementQuota> deriveAdaptiveBankStatementQuotasFromScore(List<AdaptiveSweepScore> items) {
        List<AdaptiveBankStatementQuota> out = new ArrayList<>();
        for (AdaptiveSweepScore item : items) {
            AdaptiveBankStatementQuota derived = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAdaptiveBankStatementQuota(AdaptiveBankStatementQuota item) {
        return SweepAllocationPolicies.classifySweepAllocation(item.weightedTotal());
    }
}
