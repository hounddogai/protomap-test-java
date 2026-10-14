package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.investor.distribution.estimate.SeasonalDistributionEstimate;
import com.acme.finance.investor.distribution.estimate.SeasonalDistributionEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallQuotaFromEstimateBridge {
    private CapitalCallQuotaFromEstimateBridge() {}

    public static Map<String, Double> summarizeSeasonalDistributionEstimatesForQuota(List<SeasonalDistributionEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalDistributionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallQuota> deriveCapitalCallQuotasFromEstimate(List<SeasonalDistributionEstimate> items) {
        List<CapitalCallQuota> out = new ArrayList<>();
        for (SeasonalDistributionEstimate item : items) {
            CapitalCallQuota derived = CapitalCallQuotas.newCapitalCallQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitCapitalCallQuota(CapitalCallQuota item) {
        return SeasonalDistributionEstimatePolicies.classifySeasonalDistributionEstimate(item.projectedVolume());
    }
}
