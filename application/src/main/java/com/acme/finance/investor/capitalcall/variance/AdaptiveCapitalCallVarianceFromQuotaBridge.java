package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.investor.commitment.quota.SeasonalCommitmentQuota;
import com.acme.finance.investor.commitment.quota.SeasonalCommitmentQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveCapitalCallVarianceFromQuotaBridge {
    private AdaptiveCapitalCallVarianceFromQuotaBridge() {}

    public static Map<String, Double> summarizeSeasonalCommitmentQuotasForVariance(List<SeasonalCommitmentQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCommitmentQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveCapitalCallVariance> deriveAdaptiveCapitalCallVariancesFromQuota(List<SeasonalCommitmentQuota> items) {
        List<AdaptiveCapitalCallVariance> out = new ArrayList<>();
        for (SeasonalCommitmentQuota item : items) {
            AdaptiveCapitalCallVariance derived = AdaptiveCapitalCallVariances.newAdaptiveCapitalCallVariance(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleAdaptiveCapitalCallVariance(AdaptiveCapitalCallVariance item) {
        return SeasonalCommitmentQuotaPolicies.classifySeasonalCommitmentQuota(item.adjustedExposure());
    }
}
