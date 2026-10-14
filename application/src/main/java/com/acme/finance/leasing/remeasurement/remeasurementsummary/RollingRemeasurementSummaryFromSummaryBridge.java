package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.leasing.amortization.exception.LenientAmortizationSummary;
import com.acme.finance.leasing.amortization.exception.WeightedAmortizationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingRemeasurementSummaryFromSummaryBridge {
    private RollingRemeasurementSummaryFromSummaryBridge() {}

    public static Map<String, Double> summarizeLenientAmortizationSummariesForSummary(List<LenientAmortizationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientAmortizationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingRemeasurementSummary> deriveRollingRemeasurementSummariesFromSummary(List<LenientAmortizationSummary> items) {
        List<RollingRemeasurementSummary> out = new ArrayList<>();
        for (LenientAmortizationSummary item : items) {
            RollingRemeasurementSummary derived = RollingRemeasurementSummaries.newRollingRemeasurementSummary(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRollingRemeasurementSummary(RollingRemeasurementSummary item) {
        return WeightedAmortizationExceptionPolicies.normalizeWeightedAmortizationExceptionCode(item.getCode());
    }
}
