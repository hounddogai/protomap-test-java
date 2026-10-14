package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.taxops.provision.summary.StrictProvisionSummary;
import com.acme.finance.taxops.provision.summary.StrictProvisionSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveWithholdingThresholdFromSummaryBridge {
    private AdaptiveWithholdingThresholdFromSummaryBridge() {}

    public static Map<String, Double> summarizeStrictProvisionSummariesForThreshold(List<StrictProvisionSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictProvisionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveWithholdingThreshold> deriveAdaptiveWithholdingThresholdsFromSummary(List<StrictProvisionSummary> items) {
        List<AdaptiveWithholdingThreshold> out = new ArrayList<>();
        for (StrictProvisionSummary item : items) {
            AdaptiveWithholdingThreshold derived = AdaptiveWithholdingThresholds.newAdaptiveWithholdingThreshold(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceAdaptiveWithholdingThreshold(AdaptiveWithholdingThreshold item) {
        return StrictProvisionSummaryPolicies.strictProvisionSummaryWeight(3, true);
    }
}
