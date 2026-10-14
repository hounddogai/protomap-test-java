package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.cashmgmt.pool.audit.FallbackPoolGroupPolicies;
import com.acme.finance.cashmgmt.pool.audit.WeightedPoolAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingForecastEstimateFromAgreementBridge {
    private PendingForecastEstimateFromAgreementBridge() {}

    public static Map<String, Double> summarizeWeightedPoolAgreementsForEstimate(List<WeightedPoolAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedPoolAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingForecastEstimate> derivePendingForecastEstimatesFromAgreement(List<WeightedPoolAgreement> items) {
        List<PendingForecastEstimate> out = new ArrayList<>();
        for (WeightedPoolAgreement item : items) {
            PendingForecastEstimate derived = PendingForecastEstimates.newPendingForecastEstimate(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocatePendingForecastEstimate(PendingForecastEstimate item) {
        return FallbackPoolGroupPolicies.classifyFallbackPoolGroup(item.projectedValue());
    }
}
