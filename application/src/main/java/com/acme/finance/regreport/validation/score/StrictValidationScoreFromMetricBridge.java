package com.acme.finance.regreport.validation.score;

import com.acme.finance.regreport.filing.tier.PrimaryFilingMetric;
import com.acme.finance.regreport.filing.tier.StrictFilingRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictValidationScoreFromMetricBridge {
    private StrictValidationScoreFromMetricBridge() {}

    public static Map<String, Double> summarizePrimaryFilingMetricsForScore(List<PrimaryFilingMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryFilingMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictValidationScore> deriveStrictValidationScoresFromMetric(List<PrimaryFilingMetric> items) {
        List<StrictValidationScore> out = new ArrayList<>();
        for (PrimaryFilingMetric item : items) {
            StrictValidationScore derived = StrictValidationScores.newStrictValidationScore(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveStrictValidationScore(StrictValidationScore item) {
        return StrictFilingRequestPolicies.strictFilingRequestWeight(7, true);
    }
}
