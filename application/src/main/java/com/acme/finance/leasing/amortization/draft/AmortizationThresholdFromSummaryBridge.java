package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.leasing.remeasurement.policy.RemeasurementSummary;
import com.acme.finance.leasing.remeasurement.policy.RemeasurementSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationThresholdFromSummaryBridge {
    private AmortizationThresholdFromSummaryBridge() {}

    public static Map<String, Double> summarizeRemeasurementSummariesForThreshold(List<RemeasurementSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationThreshold> deriveAmortizationThresholdsFromSummary(List<RemeasurementSummary> items) {
        List<AmortizationThreshold> out = new ArrayList<>();
        for (RemeasurementSummary item : items) {
            AmortizationThreshold derived = AmortizationThresholds.newAmortizationThreshold(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveAmortizationThreshold(AmortizationThreshold item) {
        return RemeasurementSummaryPolicies.classifyRemeasurementSummary(item.weightedLoad());
    }
}
