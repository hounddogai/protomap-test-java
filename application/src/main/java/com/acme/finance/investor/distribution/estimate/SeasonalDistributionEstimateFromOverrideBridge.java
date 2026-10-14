package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.investor.distribution.review.DistributionLedgerPolicies;
import com.acme.finance.investor.distribution.review.PendingDistributionOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalDistributionEstimateFromOverrideBridge {
    private SeasonalDistributionEstimateFromOverrideBridge() {}

    public static Map<String, Double> summarizePendingDistributionOverridesForEstimate(List<PendingDistributionOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingDistributionOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalDistributionEstimate> deriveSeasonalDistributionEstimatesFromOverride(List<PendingDistributionOverride> items) {
        List<SeasonalDistributionEstimate> out = new ArrayList<>();
        for (PendingDistributionOverride item : items) {
            SeasonalDistributionEstimate derived = SeasonalDistributionEstimates.newSeasonalDistributionEstimate(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifySeasonalDistributionEstimateExtra(SeasonalDistributionEstimate item) {
        return DistributionLedgerPolicies.distributionLedgerWeight(9, true);
    }
}
