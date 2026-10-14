package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.leasing.amortization.baseline.AmortizationAdjustment;
import com.acme.finance.leasing.amortization.baseline.AmortizationAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementDigestFromAdjustmentBridge {
    private RemeasurementDigestFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeAmortizationAdjustmentsForDigest(List<AmortizationAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementDigest> deriveRemeasurementDigestsFromAdjustment(List<AmortizationAdjustment> items) {
        List<RemeasurementDigest> out = new ArrayList<>();
        for (AmortizationAdjustment item : items) {
            RemeasurementDigest derived = RemeasurementDigests.newRemeasurementDigest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double classifyRemeasurementDigest(RemeasurementDigest item) {
        return AmortizationAdjustmentPolicies.amortizationAdjustmentWeight(9, true);
    }
}
